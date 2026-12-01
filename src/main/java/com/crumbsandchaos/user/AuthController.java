package com.crumbsandchaos.user;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Home page with the login box, sign-up, and the account (change password) page. */
@Controller
public class AuthController {

    private final AppUserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final boolean registrationEnabled;

    public AuthController(AppUserRepository users, PasswordEncoder passwordEncoder,
                          @Value("${app.registration-enabled:true}") boolean registrationEnabled) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.registrationEnabled = registrationEnabled;
    }

    @GetMapping("/")
    public String home(@AuthenticationPrincipal CurrentUser me, Model model) {
        if (me != null) {
            return "redirect:/dashboard";
        }
        model.addAttribute("registrationEnabled", registrationEnabled);
        return "home";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        if (!registrationEnabled) {
            return "redirect:/";
        }
        model.addAttribute("form", new RegistrationForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form") RegistrationForm form, BindingResult result,
                           RedirectAttributes redirect) {
        if (!registrationEnabled) {
            return "redirect:/";
        }
        if (!result.hasFieldErrors("confirmPassword") && !form.getPassword().equals(form.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "mismatch", "Passwords do not match");
        }
        if (!result.hasFieldErrors("username") && users.existsByUsernameIgnoreCase(form.getUsername())) {
            result.rejectValue("username", "taken", "This username is already taken");
        }
        if (result.hasErrors()) {
            return "register";
        }
        AppUser user = new AppUser();
        user.setUsername(form.getUsername().trim());
        user.setDisplayName(form.getDisplayName().trim());
        user.setPasswordHash(passwordEncoder.encode(form.getPassword()));
        users.save(user);
        redirect.addFlashAttribute("message", "Account created. You can log in now.");
        return "redirect:/";
    }

    @GetMapping("/account")
    public String account(Model model) {
        model.addAttribute("form", new PasswordChangeForm());
        return "account";
    }

    @PostMapping("/account/password")
    public String changePassword(@AuthenticationPrincipal CurrentUser me,
                                 @Valid @ModelAttribute("form") PasswordChangeForm form, BindingResult result,
                                 RedirectAttributes redirect) {
        AppUser user = users.findById(me.getId()).orElseThrow();
        if (!result.hasFieldErrors("currentPassword")
                && !passwordEncoder.matches(form.getCurrentPassword(), user.getPasswordHash())) {
            result.rejectValue("currentPassword", "wrong", "Current password is not correct");
        }
        if (!result.hasFieldErrors("confirmPassword") && !form.getNewPassword().equals(form.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "mismatch", "Passwords do not match");
        }
        if (result.hasErrors()) {
            return "account";
        }
        user.setPasswordHash(passwordEncoder.encode(form.getNewPassword()));
        users.save(user);
        redirect.addFlashAttribute("message", "Password changed.");
        return "redirect:/account";
    }
}
