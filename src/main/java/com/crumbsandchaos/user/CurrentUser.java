package com.crumbsandchaos.user;

import java.util.List;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

/** The logged-in user, as Spring Security sees it. Gives controllers the user's id. */
public class CurrentUser extends User {

    private final Long id;
    private final String displayName;

    public CurrentUser(AppUser user) {
        super(user.getUsername(), user.getPasswordHash(), List.of(new SimpleGrantedAuthority("ROLE_USER")));
        this.id = user.getId();
        this.displayName = user.getDisplayName();
    }

    public Long getId() { return id; }
    public String getDisplayName() { return displayName; }
}
