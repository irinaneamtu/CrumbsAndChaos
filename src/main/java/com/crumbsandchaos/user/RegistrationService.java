package com.crumbsandchaos.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Creates new accounts. Every new account starts with its own copy of the sample data. */
@Service
public class RegistrationService {

    private final AppUserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final SampleDataService sampleData;

    public RegistrationService(AppUserRepository users, PasswordEncoder passwordEncoder,
                               SampleDataService sampleData) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.sampleData = sampleData;
    }

    /**
     * Saves the new user and adds their sample data in one transaction. This is the only
     * place accounts are created, so the sample data is added exactly once per account.
     */
    @Transactional
    public AppUser register(String username, String displayName, String rawPassword) {
        AppUser user = new AppUser();
        user.setUsername(username.trim());
        user.setDisplayName(displayName.trim());
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        // saveAndFlush so the app_user row exists before the sample rows point at it.
        users.saveAndFlush(user);
        sampleData.seedFor(user.getId());
        return user;
    }
}
