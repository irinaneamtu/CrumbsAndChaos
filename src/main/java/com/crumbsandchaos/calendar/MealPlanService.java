package com.crumbsandchaos.calendar;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import org.springframework.stereotype.Service;

/** Reads the calendar and shapes it for the month, week and day pages. */
@Service
public class MealPlanService {

    static final Comparator<MealPlanEntry> ORDER = Comparator
            .comparing(MealPlanEntry::getPlanDate)
            .thenComparing(MealPlanEntry::getMealSlot)
            .thenComparing(e -> e.getMember().getMemberType())
            .thenComparing(e -> e.getMember().getName(), String.CASE_INSENSITIVE_ORDER);

    private final MealPlanEntryRepository entries;

    public MealPlanService(MealPlanEntryRepository entries) {
        this.entries = entries;
    }

    /** All entries between two dates (inclusive), in a stable order. */
    public List<MealPlanEntry> entries(Long userId, LocalDate from, LocalDate to) {
        List<MealPlanEntry> list = new ArrayList<>(entries.findByUserIdAndPlanDateBetween(userId, from, to));
        list.sort(ORDER);
        return list;
    }

    /** For each day, the meals planned, grouped by slot and recipe. */
    public Map<LocalDate, List<SlotSummary>> summarize(List<MealPlanEntry> list) {
        Map<LocalDate, Map<MealSlot, Map<Long, SlotSummary.RecipeGroup>>> tmp = new TreeMap<>();
        for (MealPlanEntry e : list) {
            var bySlot = tmp.computeIfAbsent(e.getPlanDate(), d -> new EnumMap<>(MealSlot.class));
            var byRecipe = bySlot.computeIfAbsent(e.getMealSlot(), s -> new LinkedHashMap<>());
            byRecipe.computeIfAbsent(e.getRecipe().getId(),
                            id -> new SlotSummary.RecipeGroup(id, e.getRecipe().getName(), new ArrayList<>()))
                    .memberNames().add(e.getMember().getName());
        }
        Map<LocalDate, List<SlotSummary>> result = new TreeMap<>();
        tmp.forEach((date, bySlot) -> {
            List<SlotSummary> slots = new ArrayList<>();
            bySlot.forEach((slot, byRecipe) -> slots.add(new SlotSummary(slot, new ArrayList<>(byRecipe.values()))));
            result.put(date, slots);
        });
        return result;
    }

    /** Weeks (Monday to Sunday) that cover a month, for a month grid. */
    public static List<List<LocalDate>> monthGrid(YearMonth month) {
        LocalDate start = month.atDay(1).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate end = month.atEndOfMonth().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        List<List<LocalDate>> weeks = new ArrayList<>();
        for (LocalDate d = start; !d.isAfter(end); d = d.plusWeeks(1)) {
            weeks.add(week(d));
        }
        return weeks;
    }

    /** The seven days (Monday to Sunday) of the week that contains {@code day}. */
    public static List<LocalDate> week(LocalDate day) {
        LocalDate monday = day.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        List<LocalDate> days = new ArrayList<>(7);
        for (int i = 0; i < 7; i++) {
            days.add(monday.plusDays(i));
        }
        return days;
    }
}
