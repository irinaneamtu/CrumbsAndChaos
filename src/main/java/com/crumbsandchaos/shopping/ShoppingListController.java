package com.crumbsandchaos.shopping;

import com.crumbsandchaos.calendar.MealPlanEntry;
import com.crumbsandchaos.calendar.MealPlanService;
import com.crumbsandchaos.family.FamilyMember;
import com.crumbsandchaos.family.FamilyMemberRepository;
import com.crumbsandchaos.store.Store;
import com.crumbsandchaos.store.StoreRepository;
import com.crumbsandchaos.user.CurrentUser;
import com.crumbsandchaos.web.NotFoundException;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Lists page (all shopping lists, newest first) and the page of one list. */
@Controller
@RequestMapping("/lists")
public class ShoppingListController {

    private static final int MAX_DAYS = 62;

    private final ShoppingListRepository lists;
    private final StoreRepository stores;
    private final FamilyMemberRepository members;
    private final MealPlanService planService;

    public ShoppingListController(ShoppingListRepository lists, StoreRepository stores,
                                  FamilyMemberRepository members, MealPlanService planService) {
        this.lists = lists;
        this.stores = stores;
        this.members = members;
        this.planService = planService;
    }

    @GetMapping
    public String all(@AuthenticationPrincipal CurrentUser me, Model model) {
        model.addAttribute("lists", lists.findByUserIdOrderByCreatedAtDescIdDesc(me.getId()));
        return "lists/list";
    }

    @GetMapping("/new")
    public String newForm(@AuthenticationPrincipal CurrentUser me, Model model) {
        ShoppingListForm form = new ShoppingListForm();
        LocalDate today = LocalDate.now();
        form.setStartDate(today);
        form.setEndDate(today.plusDays(6));
        form.setName("Groceries " + today.format(DateTimeFormatter.ofPattern("d MMM")) + " - "
                + today.plusDays(6).format(DateTimeFormatter.ofPattern("d MMM")));
        List<FamilyMember> family = members.findByUserIdOrderByMemberTypeAscNameAsc(me.getId());
        form.setMemberIds(family.stream().map(FamilyMember::getId).toList());
        return showForm(me, model, form);
    }

    @PostMapping
    @Transactional
    public String create(@AuthenticationPrincipal CurrentUser me, @Valid @ModelAttribute("form") ShoppingListForm form,
                         BindingResult result, Model model, RedirectAttributes redirect) {
        if (form.getStartDate() != null && form.getEndDate() != null) {
            if (form.getEndDate().isBefore(form.getStartDate())) {
                result.rejectValue("endDate", "order", "End date must be on or after the start date");
            } else if (form.getStartDate().plusDays(MAX_DAYS).isBefore(form.getEndDate())) {
                result.rejectValue("endDate", "range", "Pick at most " + MAX_DAYS + " days");
            }
        }
        if (form.getMemberIds() == null || form.getMemberIds().isEmpty()) {
            result.rejectValue("memberIds", "required", "Tick at least one family member");
        }
        Store store = form.getStoreId() == null ? null
                : stores.findByIdAndUserId(form.getStoreId(), me.getId()).orElse(null);
        if (form.getStoreId() != null && store == null) {
            result.rejectValue("storeId", "invalid", "Choose a store");
        }
        if (result.hasErrors()) {
            return showForm(me, model, form);
        }

        Set<Long> memberIds = new HashSet<>(form.getMemberIds());
        List<MealPlanEntry> planned = planService.entries(me.getId(), form.getStartDate(), form.getEndDate())
                .stream().filter(e -> memberIds.contains(e.getMember().getId())).toList();

        ShoppingList list = new ShoppingList();
        list.setUserId(me.getId());
        list.setName(form.getName().trim());
        list.setStore(store);
        list.setStartDate(form.getStartDate());
        list.setEndDate(form.getEndDate());
        list.setNotes(StringUtils.hasText(form.getNotes()) ? form.getNotes().trim() : null);
        ShoppingListCalculator.calculate(planned, store).forEach(list::addItem);
        lists.save(list);

        redirect.addFlashAttribute(planned.isEmpty() ? "error" : "message", planned.isEmpty()
                ? "Nothing is planned in the calendar for those days, so the list is empty."
                : "Shopping list created from " + planned.size() + " planned meal(s).");
        return "redirect:/lists/" + list.getId();
    }

    @GetMapping("/{id}")
    public String view(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, Model model) {
        model.addAttribute("list", find(me, id));
        return "lists/view";
    }

    @PostMapping("/{id}/items/{itemId}/toggle")
    @Transactional
    public String toggle(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, @PathVariable Long itemId) {
        ShoppingList list = find(me, id);
        list.getItems().stream().filter(i -> i.getId().equals(itemId)).findFirst()
                .ifPresent(i -> i.setChecked(!i.isChecked()));
        return "redirect:/lists/" + id + "#item-" + itemId;
    }

    @PostMapping("/{id}/delete")
    public String delete(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, RedirectAttributes redirect) {
        ShoppingList list = find(me, id);
        lists.delete(list);
        redirect.addFlashAttribute("message", "List " + list.getName() + " deleted.");
        return "redirect:/lists";
    }

    private ShoppingList find(CurrentUser me, Long id) {
        return lists.findByIdAndUserId(id, me.getId()).orElseThrow(NotFoundException::new);
    }

    private String showForm(CurrentUser me, Model model, ShoppingListForm form) {
        model.addAttribute("form", form);
        model.addAttribute("stores", stores.findByUserIdOrderByNameAsc(me.getId()));
        model.addAttribute("members", members.findByUserIdOrderByMemberTypeAscNameAsc(me.getId()));
        return "lists/form";
    }
}
