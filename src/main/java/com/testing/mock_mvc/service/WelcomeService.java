// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.mock_mvc.service;

import org.springframework.stereotype.Service;

/**
 * This is a Spring Service class called WelcomeService.
 *
 * @Service:
 * - Marks this class as a "Service" component in the Spring framework.
 * - Service classes contain business logic (rules and operations).
 * - Spring will automatically detect and manage this class as a bean.
 */
@Service
public class WelcomeService {

    /**
     * This method generates a greeting message for a user.
     *
     * @param name - The name of the user.
     * @return A personalized welcome message.
     *
     * Example:
     * greetMessage1("Alice") → "Welcome, Alice to the world of programming!!!"
     */
    public String greetMessage1(String name) {
        return String.format("Welcome, %s to the world of programming!!!", name);
    }

    /**
     * This method generates another type of greeting message.
     *
     * @param name - The name of the user.
     * @return A personalized contest selection message.
     *
     * Example:
     * greetMessage2("Bob") → "Welcome, Bob You are selected to the contest!!!"
     */
    public String greetMessage2(String name) {
        return String.format("Welcome, %s You are selected to the contest!!!", name);
    }
}