// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.mock_mvc;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * This is a Spring Boot test class.
 *
 * @SpringBootTest:
 * - Tells Spring Boot to start the full application context for testing.
 * - It loads all beans, configurations, and environment settings.
 * - Useful for integration testing (testing how components work together).
 */
@SpringBootTest
class MockMvcApplicationTests {

    /**
     * This test checks if the Spring application context loads successfully.
     *
     * If the context fails to start (due to misconfiguration, missing beans, etc.),
     * this test will fail.
     *
     * It’s a basic "smoke test" to ensure the application wiring is correct.
     */
    @Test
    void contextLoads() {
        // No logic needed here.
        // If the application context starts without errors, the test passes.
    }
}