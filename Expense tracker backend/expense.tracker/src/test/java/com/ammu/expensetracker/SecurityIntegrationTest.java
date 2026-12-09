
package com.ammu.expensetracker;

import com.ammu.expensetracker.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtService jwtService;

    @Test
    void testAccessWithoutToken() throws Exception {
        mockMvc.perform(get("/expenses/user"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testAccessWithValidUserToken() throws Exception {

        UserDetails userDetails = User.withUsername("jwtuser")
                .password("password")
                .roles("USER")
                .build();

        String token = jwtService.generateToken(userDetails);

        mockMvc.perform(get("/expenses/user")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }
    @Test
    void testUserCannotAccessAdminEndpoint() throws Exception {

        UserDetails userDetails = User.withUsername("jwtuser")
                .password("password")
                .roles("USER")
                .build();

        String token = jwtService.generateToken(userDetails);

        mockMvc.perform(get("/expenses/admin")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }
    @Test
    void testAdminCanAccessAdminEndpoint() throws Exception {

        UserDetails userDetails = User.withUsername("admin")
                .password("password")
                .roles("ADMIN")
                .build();

        String token = jwtService.generateToken(userDetails);

        mockMvc.perform(get("/expenses/admin")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void testAccessWithMalformedToken() throws Exception {

        mockMvc.perform(get("/expenses/user")
                        .header("Authorization", "Bearer invalid-token"))
                .andExpect(status().isUnauthorized());
    }

}
