package com.crumbsandchaos.web;

import com.crumbsandchaos.user.CurrentUser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/** Values every page template can use. */
@ControllerAdvice
public class GlobalModelAttributes {

    private final String currency;

    public GlobalModelAttributes(@Value("${app.currency:RON}") String currency) {
        this.currency = currency;
    }

    @ModelAttribute("currentUser")
    public CurrentUser currentUser(@AuthenticationPrincipal CurrentUser me) {
        return me;
    }

    @ModelAttribute("currency")
    public String currency() {
        return currency;
    }
}
