package com.crumbsandchaos.web;

import com.crumbsandchaos.calendar.MealPlanService;
import com.crumbsandchaos.calendar.MealSlot;
import com.crumbsandchaos.user.CurrentUser;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/** The page you land on after logging in: a month calendar and links to every section. */
@Controller
public class DashboardController {

    private final MealPlanService planService;

    public DashboardController(MealPlanService planService) {
        this.planService = planService;
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal CurrentUser me,
                            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth month,
                            Model model) {
        YearMonth shown = month != null ? month : YearMonth.now();
        List<List<LocalDate>> weeks = MealPlanService.monthGrid(shown);
        LocalDate first = weeks.get(0).get(0);
        LocalDate last = weeks.get(weeks.size() - 1).get(6);

        model.addAttribute("month", shown);
        model.addAttribute("prevMonth", shown.minusMonths(1));
        model.addAttribute("nextMonth", shown.plusMonths(1));
        model.addAttribute("weeks", weeks);
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("plan", planService.summarize(planService.entries(me.getId(), first, last)));
        model.addAttribute("slots", MealSlot.values());
        return "dashboard";
    }
}
