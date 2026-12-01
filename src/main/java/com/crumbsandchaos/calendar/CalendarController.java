package com.crumbsandchaos.calendar;

import com.crumbsandchaos.family.FamilyMember;
import com.crumbsandchaos.family.FamilyMemberRepository;
import com.crumbsandchaos.recipe.Recipe;
import com.crumbsandchaos.recipe.RecipeCategory;
import com.crumbsandchaos.recipe.RecipeRepository;
import com.crumbsandchaos.user.CurrentUser;
import com.crumbsandchaos.web.NotFoundException;
import java.time.LocalDate;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Calendar: a week overview and a page per day to plan meals for each family member. */
@Controller
@RequestMapping("/calendar")
public class CalendarController {

    private final MealPlanService planService;
    private final MealPlanEntryRepository entries;
    private final RecipeRepository recipes;
    private final FamilyMemberRepository members;

    public CalendarController(MealPlanService planService, MealPlanEntryRepository entries,
                              RecipeRepository recipes, FamilyMemberRepository members) {
        this.planService = planService;
        this.entries = entries;
        this.recipes = recipes;
        this.members = members;
    }

    @GetMapping
    public String week(@AuthenticationPrincipal CurrentUser me,
                       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                       Model model) {
        LocalDate day = date != null ? date : LocalDate.now();
        List<LocalDate> days = MealPlanService.week(day);
        var plan = planService.summarize(planService.entries(me.getId(), days.get(0), days.get(6)));

        // rows = meal slots, columns = days
        List<Map<String, Object>> rows = new ArrayList<>();
        for (MealSlot slot : MealSlot.values()) {
            List<List<SlotSummary.RecipeGroup>> cells = new ArrayList<>();
            for (LocalDate d : days) {
                cells.add(plan.getOrDefault(d, List.of()).stream()
                        .filter(s -> s.slot() == slot)
                        .flatMap(s -> s.recipes().stream())
                        .toList());
            }
            rows.add(Map.of("slot", slot, "cells", cells));
        }
        model.addAttribute("days", days);
        model.addAttribute("rows", rows);
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("prevWeek", days.get(0).minusWeeks(1));
        model.addAttribute("nextWeek", days.get(0).plusWeeks(1));
        return "calendar/week";
    }

    @GetMapping("/day/{date}")
    public String day(@AuthenticationPrincipal CurrentUser me,
                      @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date, Model model) {
        List<MealPlanEntry> dayEntries = planService.entries(me.getId(), date, date);
        Map<MealSlot, List<MealPlanEntry>> bySlot = new EnumMap<>(MealSlot.class);
        for (MealSlot slot : MealSlot.values()) {
            bySlot.put(slot, new ArrayList<>());
        }
        dayEntries.forEach(e -> bySlot.get(e.getMealSlot()).add(e));

        List<Recipe> allRecipes = recipes.findByUserIdOrderByCategoryAscNameAsc(me.getId());
        Map<RecipeCategory, List<Recipe>> recipesByCategory = new EnumMap<>(RecipeCategory.class);
        for (RecipeCategory c : RecipeCategory.values()) {
            recipesByCategory.put(c, allRecipes.stream().filter(r -> r.getCategory() == c)
                    .sorted(Comparator.comparing(Recipe::getName, String.CASE_INSENSITIVE_ORDER)).toList());
        }

        model.addAttribute("date", date);
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("slots", MealSlot.values());
        model.addAttribute("entriesBySlot", bySlot);
        model.addAttribute("recipesByCategory", recipesByCategory);
        model.addAttribute("hasRecipes", !allRecipes.isEmpty());
        model.addAttribute("members", members.findByUserIdOrderByMemberTypeAscNameAsc(me.getId()));
        return "calendar/day";
    }

    @PostMapping("/day/{date}/entries")
    public String addEntries(@AuthenticationPrincipal CurrentUser me,
                             @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                             @RequestParam MealSlot slot, @RequestParam(required = false) Long recipeId,
                             @RequestParam(required = false) List<Long> memberIds,
                             @RequestParam(required = false) String notes, RedirectAttributes redirect) {
        String back = "redirect:/calendar/day/" + date + "#" + slot.name();
        if (recipeId == null) {
            redirect.addFlashAttribute("error", "Choose a recipe for " + slot.getLabel().toLowerCase() + ".");
            return back;
        }
        if (memberIds == null || memberIds.isEmpty()) {
            redirect.addFlashAttribute("error", "Tick at least one family member.");
            return back;
        }
        Recipe recipe = recipes.findByIdAndUserId(recipeId, me.getId()).orElseThrow(NotFoundException::new);
        String cleanNotes = StringUtils.hasText(notes) ? notes.trim() : null;
        if (cleanNotes != null && cleanNotes.length() > 255) {
            cleanNotes = cleanNotes.substring(0, 255);
        }
        int added = 0;
        for (FamilyMember member : members.findByUserIdAndIdIn(me.getId(), memberIds)) {
            if (!entries.existsByUserIdAndPlanDateAndMealSlotAndMemberIdAndRecipeId(
                    me.getId(), date, slot, member.getId(), recipe.getId())) {
                entries.save(new MealPlanEntry(me.getId(), date, slot, member, recipe, cleanNotes));
                added++;
            }
        }
        redirect.addFlashAttribute("message",
                added == 0 ? "That was already planned." : recipe.getName() + " added to " + slot.getLabel().toLowerCase() + ".");
        return back;
    }

    @PostMapping("/entries/{id}/delete")
    public String deleteEntry(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id,
                              RedirectAttributes redirect) {
        MealPlanEntry entry = entries.findByIdAndUserId(id, me.getId()).orElseThrow(NotFoundException::new);
        entries.delete(entry);
        redirect.addFlashAttribute("message", "Removed " + entry.getRecipe().getName() + " for " + entry.getMember().getName() + ".");
        return "redirect:/calendar/day/" + entry.getPlanDate() + "#" + entry.getMealSlot().name();
    }

    /** Copies every meal of one day to another day (handy for leftovers or repeating a good day). */
    @PostMapping("/day/{date}/copy")
    @Transactional
    public String copyDay(@AuthenticationPrincipal CurrentUser me,
                          @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate targetDate,
                          RedirectAttributes redirect) {
        int copied = 0;
        for (MealPlanEntry e : planService.entries(me.getId(), date, date)) {
            if (!entries.existsByUserIdAndPlanDateAndMealSlotAndMemberIdAndRecipeId(
                    me.getId(), targetDate, e.getMealSlot(), e.getMember().getId(), e.getRecipe().getId())) {
                entries.save(new MealPlanEntry(me.getId(), targetDate, e.getMealSlot(), e.getMember(), e.getRecipe(), e.getNotes()));
                copied++;
            }
        }
        redirect.addFlashAttribute("message", copied + " meal(s) copied to this day.");
        return "redirect:/calendar/day/" + targetDate;
    }
}
