package com.crumbsandchaos;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import com.crumbsandchaos.user.AppUserDetailsService;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mysql.MySQLContainer;

/**
 * Starts the whole app against a real MySQL 8.4 in Docker, runs the Flyway migrations
 * (schema + sample data) and opens every page as the demo user.
 * Skipped automatically when Docker is not available.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers(disabledWithoutDocker = true)
class CrumbsAndChaosApplicationIT {

    @Container
    @ServiceConnection
    static MySQLContainer mysql = new MySQLContainer("mysql:8.4");

    @Autowired
    MockMvc mvc;

    @Autowired
    AppUserDetailsService userDetailsService;

    @Test
    void homePageShowsLogin() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Log in")));
    }

    @Test
    void pagesNeedLogin() throws Exception {
        mvc.perform(get("/ingredients")).andExpect(status().is3xxRedirection());
    }

    @Test
    void demoUserCanLogIn() throws Exception {
        mvc.perform(formLogin("/login").user("demo").password("crumbs-demo"))
                .andExpect(authenticated())
                .andExpect(redirectedUrl("/dashboard"));
    }

    @Test
    void everyPageRenders() throws Exception {
        var demo = userDetailsService.loadUserByUsername("demo");
        for (String url : new String[] {"/dashboard", "/ingredients", "/ingredients/new", "/stores", "/recipes",
                "/recipes/new", "/family", "/family/new", "/calendar", "/lists", "/lists/new", "/account"}) {
            mvc.perform(get(url).with(user(demo))).andExpect(result -> org.assertj.core.api.Assertions.assertThat(result.getResponse().getStatus()).as(url + " -> " + result.getResponse().getRedirectedUrl()).isEqualTo(200));
        }
    }
}
