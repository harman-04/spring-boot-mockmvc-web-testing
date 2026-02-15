// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.mock_mvc.controller;

import com.testing.mock_mvc.service.WelcomeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * This is a Spring MVC Controller class called WelcomeController.
 *
 * @Controller:
 * - Marks this class as a Spring MVC controller.
 * - Controllers handle incoming HTTP requests and return responses.
 * - In this case, responses are views (HTML pages).
 */
@Controller
public class WelcomeController {

    // Dependency: WelcomeService
    // Declared as final so it must be initialized in the constructor.
    private final WelcomeService welcomeService;

    /**
     * Constructor-based dependency injection.
     *
     * Spring automatically provides a WelcomeService bean
     * when creating this WelcomeController object.
     */
    public WelcomeController(WelcomeService welcomeService) {
        this.welcomeService = welcomeService;
    }

    /**
     * Handles GET requests to the root URL ("/").
     *
     * @GetMapping("/"):
     * - Maps HTTP GET requests at "/" to this method.
     *
     * Steps:
     * 1. Accepts a "name" parameter from the request.
     * 2. Calls WelcomeService.greetMessage1(name) to generate a greeting.
     * 3. Adds the greeting to the Model with the key "welcome".
     * 4. Returns the view name "welcome-page" (Spring will look for welcome-page.html).
     */
    @GetMapping("/")
    public String greeting1(String name, Model model) {
        model.addAttribute("welcome", welcomeService.greetMessage1(name));
        return "welcome-page";
    }

    /**
     * Handles GET requests to "/event".
     *
     * @GetMapping("/event"):
     * - Maps HTTP GET requests at "/event" to this method.
     *
     * Steps:
     * 1. Accepts a "name" parameter from the request.
     * 2. Calls WelcomeService.greetMessage2(name) to generate a contest greeting.
     * 3. Adds the greeting to the Model with the key "welcomeToEvent".
     * 4. Returns the view name "event-page" (Spring will look for event-page.html).
     */
    @GetMapping("/event")
    public String greeting2(String name, Model model) {
        model.addAttribute("welcomeToEvent", welcomeService.greetMessage2(name));
        return "event-page";
    }
}