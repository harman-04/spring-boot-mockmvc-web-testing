// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.mock_mvc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
// AutoConfigureMockMvc automatically sets up MockMvc for testing controllers.

import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get; // For GET requests
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print; // For printing request/response
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*; // For assertions on response

/**
 * This is a Spring Boot test class for testing the WelcomeController.
 *
 * @SpringBootTest:
 * - Boots up the full Spring application context for testing.
 *
 * @AutoConfigureMockMvc:
 * - Configures MockMvc automatically so you can test controllers without starting a real server.
 */
@SpringBootTest
@AutoConfigureMockMvc
public class WelcomeAppTest {

    // MockMvc is injected by Spring.
    // It allows you to simulate HTTP requests and test controllers.
    @Autowired
    private MockMvc mockMvc;

    /**
     * Test #1: Verify the root endpoint ("/").
     *
     * Steps:
     * 1. Perform a GET request to "/" with parameter name="Tushar".
     * 2. Expect HTTP status 200 (OK).
     * 3. Expect the model to contain attribute "welcome" with the correct greeting.
     * 4. Expect the view name to be "welcome-page".
     * 5. Print the request/response details for debugging.
     */
    @Test
    void testWelcome() throws Exception {
        mockMvc.perform(get("/").param("name", "Tushar"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("welcome",
                        "Welcome, Tushar to the world of programming!!!"))
                .andExpect(view().name("welcome-page"))
                .andDo(print());
    }

    /**
     * Test #2: Verify the "/event" endpoint.
     *
     * Steps:
     * 1. Perform a GET request to "/event" with parameter name="Kamal".
     * 2. Expect HTTP status 200 (OK).
     * 3. Expect the model to contain attribute "welcomeToEvent" with the correct greeting.
     * 4. Expect the view name to be "event-page".
     * 5. Print the request/response details for debugging.
     */
    @Test
    void testWelcomeToEvent() throws Exception {
        mockMvc.perform(get("/event").param("name", "Kamal"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("welcomeToEvent",
                        "Welcome, Kamal You are selected to the contest!!!"))
                .andExpect(view().name("event-page"))
                .andDo(print());
    }
}