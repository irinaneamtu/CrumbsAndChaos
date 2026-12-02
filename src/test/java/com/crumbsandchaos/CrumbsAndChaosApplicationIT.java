package com.crumbsandchaos;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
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

    @Autowired
    JdbcTemplate jdbc;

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

    @Test
    void newUserGetsTheSameSampleDataAsDemo() throws Exception {
        mvc.perform(post("/register").with(csrf())
                        .param("username", "newcook")
                        .param("displayName", "New Cook")
                        .param("password", "new-cook-pass")
                        .param("confirmPassword", "new-cook-pass"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        long demoId = jdbc.queryForObject("SELECT id FROM app_user WHERE username = 'demo'", Long.class);
        long newId = jdbc.queryForObject("SELECT id FROM app_user WHERE username = 'newcook'", Long.class);
        assertThat(sampleDataCounts(newId)).isEqualTo(sampleDataCounts(demoId)).doesNotContain(0L);

        // The copy is the new user's own: their recipes point only at their own ingredients.
        assertThat(jdbc.queryForObject("""
                SELECT COUNT(*) FROM recipe_ingredient ri
                JOIN recipe r ON r.id = ri.recipe_id JOIN ingredient i ON i.id = ri.ingredient_id
                WHERE r.user_id = ? AND i.user_id <> ?""", Long.class, newId, newId)).isZero();

        mvc.perform(formLogin("/login").user("newcook").password("new-cook-pass")).andExpect(authenticated());
        var newcook = userDetailsService.loadUserByUsername("newcook");
        mvc.perform(get("/recipes").with(user(newcook)))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Red lentil soup")));
    }

    /** Row counts of every kind of sample data owned by the user. */
    private java.util.List<Long> sampleDataCounts(long userId) {
        return java.util.stream.Stream.of(
                "SELECT COUNT(*) FROM store WHERE user_id = ?",
                "SELECT COUNT(*) FROM ingredient WHERE user_id = ?",
                "SELECT COUNT(*) FROM ingredient_store x JOIN ingredient i ON i.id = x.ingredient_id WHERE i.user_id = ?",
                "SELECT COUNT(*) FROM recipe WHERE user_id = ?",
                "SELECT COUNT(*) FROM recipe_ingredient x JOIN recipe r ON r.id = x.recipe_id WHERE r.user_id = ?",
                "SELECT COUNT(*) FROM family_member WHERE user_id = ?",
                "SELECT COUNT(*) FROM meal_plan_entry WHERE user_id = ?",
                "SELECT COUNT(*) FROM shopping_list WHERE user_id = ?",
                "SELECT COUNT(*) FROM shopping_list_item x JOIN shopping_list l ON l.id = x.list_id WHERE l.user_id = ?")
                .map(sql -> jdbc.queryForObject(sql, Long.class, userId))
                .toList();
    }
}
