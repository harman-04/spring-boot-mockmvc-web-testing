// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.mock_mvc;

import com.testing.mock_mvc.controller.WelcomeController;
import com.testing.mock_mvc.service.WelcomeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
// @WebMvcTest is used for controller layer testing only.
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get; // For GET requests
import static org.mockito.Mockito.when; // For defining mock behavior
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*; // For assertions on response

/**
 * This is a slice test for the WelcomeController.
 *
 * @WebMvcTest:
 * - Loads only the web layer (controllers, filters, etc.).
 * - Does NOT load the entire Spring Boot application context.
 * - Useful for testing controllers in isolation.
 */
@WebMvcTest(controllers = WelcomeController.class)
public class WelcomeControllerSliceTest {

    // MockMvc is injected by Spring.
    // It allows you to simulate HTTP requests and test controllers.
    @Autowired
    private MockMvc mockMvc;

    /**
     * @MockitoBean:
     * - Creates a Mockito mock for WelcomeService.
     * - Replaces the real WelcomeService bean in the Spring context.
     * - Useful when you want to test the controller without running actual service logic.
     */
    @MockitoBean
    private WelcomeService welcomeService;

    /**
     * Test #1: Verify the root endpoint ("/") using slice testing.
     *
     * Steps:
     * 1. Define mock behavior: when greetMessage1("Tushar") is called, return a specific greeting.
     * 2. Perform a GET request to "/" with parameter name="Tushar".
     * 3. Expect HTTP status 200 (OK).
     * 4. Expect the model to contain attribute "welcome" with the mocked greeting.
     * 5. Expect the view name to be "welcome-page".
     */
    @Test
    void testWelcome_Slice() throws Exception {
        // Step 1: Define mock behavior.
        when(welcomeService.greetMessage1("Tushar"))
                .thenReturn("Welcome, Tushar to the world of programming!!!");

        // Step 2: Perform request and verify response.
        mockMvc.perform(get("/").param("name", "Tushar"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("welcome",
                        "Welcome, Tushar to the world of programming!!!"))
                .andExpect(view().name("welcome-page"));
    }
}