
#  Spring MVC Testing: MockMvc & Slice Testing

## Overview

When testing a Web Controller, we need to know:

1. Does the URL mapping work?
2. Does it handle request parameters correctly?
3. Does it pass the right data to the Model?
4. Does it return the correct HTML view name?

**MockMvc** allows us to do all of this in a fast, mock-servlet environment.

---

##  Core Concepts

### 1. MockMvc: The Browser Simulator

`MockMvc` is the heart of Web testing in Spring. It sends "fake" HTTP requests to your controller and allows you to verify the results fluently.

* **`.perform(get("/"))`**: Simulates an HTTP GET request.
* **`.param("name", "Tushar")`**: Adds a query parameter to the URL.
* **`.andExpect(status().isOk())`**: Verifies the HTTP response is 200 OK.
* **`.andExpect(view().name("..."))`**: Verifies that the Controller is pointing to the correct Thymeleaf file.

### 2. Full Integration vs. Slice Testing

You have implemented two powerful testing strategies:

#### A. @SpringBootTest + @AutoConfigureMockMvc

This starts the **entire application context**. It tests the Controller, the Service, and all other beans working together. This is a "Full Stack" test.

#### B. @WebMvcTest (Slicing)

This is a **Slice Test**. It only starts the web layer (Controllers).

* It is much faster.
* It doesn't load Services or Repositories.
* **`@MockitoBean`**: Since the Service isn't loaded, we "mock" it. This isolates the Controller logic from the Service logic.

---
This code demonstrates two essential ways to test a Spring MVC web application using **MockMvc**: **Integration Testing** (full context) and **Web Layer Slicing** (partial context).

It features a classic Spring MVC setup using **Thymeleaf** for rendering HTML views, and shows how to verify everything from HTTP status codes to the final view names and model attributes without actually launching a real browser or a server port.

---

### 1. High-Level Architecture Diagram

This diagram shows the relationship between your web controllers, services, and Thymeleaf templates, as well as the specialized testing entry points.

```mermaid
graph TD
    Client["MockMvc / Postman"] --> Dispatcher["DispatcherServlet"]

    subgraph Spring_Context ["Spring Context (Web Layer)"]
        Dispatcher --> WelcomeCtrl["WelcomeController"]
        WelcomeCtrl --> WelcomeSvc["WelcomeSvc (Real or Mocked)"]

        subgraph Strategies ["Testing Strategies"]
            IntegrationTest["@SpringBootTest<br/>(Loads FULL Application Context)"]
            SliceTest["@WebMvcTest<br/>(Loads ONLY Controller Layer)"]
        end
    end

    WelcomeCtrl --> Model["Model Map"]
    WelcomeCtrl --> ViewResolver["Thymeleaf ViewResolver"]

    subgraph Views ["resources/templates"]
        ViewResolver --> Template1["welcome-page.html"]
        ViewResolver --> Template2["event-page.html"]
    end

    IntegrationTest -.-> Client
    SliceTest -.-> Client

%% UNIVERSAL THEME STYLING
    style IntegrationTest fill:#bbdefb,stroke:#0d47a1,stroke-width:2px,color:#000
    style SliceTest fill:#fff9c4,stroke:#fbc02d,stroke-width:2px,color:#000
    style WelcomeCtrl fill:#c8e6c9,stroke:#1b5e20,stroke-width:2px,color:#000
    style WelcomeSvc fill:#eeeeee,stroke:#616161,stroke-dasharray: 5 5,color:#000
    style Spring_Context fill:#f5c4,stroke:#9e9e9e
```

---

### 2. Sequence Diagram: Integration Test (`testWelcome`)

This flow details what happens when you use `@SpringBootTest`. The entire application (Controller + real Service) is wired together.

```mermaid
sequenceDiagram
    autonumber
    participant Mock as MockMvc
    participant DS as DispatcherServlet
    participant Ctrl as WelcomeController
    participant Svc as WelcomeService
    participant View as Thymeleaf Engine

    Note over Mock, View: === Full Context Integration Test ===

    Mock->>DS: GET /?name=Tushar
    activate DS
    DS->>Ctrl: greeting1("Tushar", model)
    activate Ctrl
    
    Ctrl->>Svc: greetMessage1("Tushar")
    activate Svc
    Svc-->>Ctrl: "Welcome, Tushar..."
    deactivate Svc
    
    Ctrl->>Ctrl: model.addAttribute("welcome", msg)
    Ctrl-->>DS: "welcome-page" (view name)
    deactivate Ctrl
    
    DS->>View: Render "welcome-page" with Model
    View-->>DS: HTML Content
    DS-->>Mock: HTTP 200 OK + Body
    deactivate DS

    Note right of Mock: andExpect(status().isOk())<br/>andExpect(view().name("welcome-page"))

```

---

### 3. Sequence Diagram: Controller Slice Test (`testWelcome_Slice`)

This details the `@WebMvcTest` approach. Here, `WelcomeService` is a **Mock** (using `@MockitoBean`). The actual logic of the service is replaced with predefined behavior.

```mermaid
sequenceDiagram
    autonumber
    participant Mock as MockMvc
    participant DS as DispatcherServlet
    participant Ctrl as WelcomeController
    participant MockSvc as WelcomeService (MOCKED)

    Note over Mock, MockSvc: === Web Layer Slice Test ===

    Note right of Mock: Arrange: when(service.greet1("Tushar")).thenReturn("...")
    
    Mock->>DS: GET /?name=Tushar
    activate DS
    DS->>Ctrl: greeting1("Tushar", model)
    activate Ctrl
    
    Ctrl->>MockSvc: greetMessage1("Tushar")
    activate MockSvc
    Note right of MockSvc: Mock intercepts and returns predefined string
    MockSvc-->>Ctrl: "Welcome, Tushar..."
    deactivate MockSvc
    
    Ctrl->>Ctrl: model.addAttribute("welcome", msg)
    Ctrl-->>DS: "welcome-page"
    deactivate Ctrl
    
    DS-->>Mock: HTTP 200 OK
    deactivate DS

    Note right of Mock: andExpect(model().attribute("welcome", "..."))

```

---

### 4. Technical Summary Table

| Feature | `@SpringBootTest` (Integration) | `@WebMvcTest` (Slice) |
| --- | --- | --- |
| **Context** | Loads **full** Application Context. | Loads **only** web-relevant beans (Controllers, Filters). |
| **Dependencies** | Uses **real** service beans (WelcomeService). | Uses **mocked** service beans via `@MockitoBean`. |
| **Speed** | Slower (starts the whole engine). | Very Fast (targeted testing). |
| **Best Use Case** | Testing full feature flow and wiring. | Testing Controller logic, routing, and validation. |
| **View Rendering** | Verifies view name and model content. | Verifies view name and model content. |

---
##  Component Reference

### `WelcomeController.java`

A standard Spring MVC controller using a `Model` to pass data to the front-end. It relies on `WelcomeService` to generate the message strings.

### `WelcomeAppTest.java` (Integration)

This test verifies the actual output of the `WelcomeService` being rendered through the Controller. It ensures the "wiring" between the two classes is perfect.

### `WelcomeControllerSliceTest.java` (Isolated)

By using `when(welcomeService.greetMessage1(...)).thenReturn(...)`, we test the Controller in a vacuum. We aren't testing if the Service works; we are testing if the Controller knows how to *use* the Service and handle the URL.

---

##  Key Takeaways

* **View Verification**: Unlike REST APIs that return JSON, these tests verify **Thymeleaf** view names (`welcome-page`, `event-page`).
* **Fluent Assertions**: The `.andExpect` chain makes it easy to verify multiple parts of the HTTP response (status, model, view, headers) in one block.
* **Debugging**: `.andDo(print())` is a lifesaver—it prints the entire HTTP request and response details to the console so you can see exactly what happened during the test.
### WelcomeService
- **@Service Annotation:** Marks this class as a Spring-managed service bean.
- **Business Logic Layer:** Service classes contain reusable logic (like generating greetings).
- **String.format():** Used to insert the user’s name into the message dynamically.
- **Two Methods:** Each method provides a different type of greeting.

### WelcomeController
- **@Controller:** Marks this class as a Spring MVC controller that handles web requests.
- **@GetMapping:** Maps HTTP GET requests to specific methods.
- **Model:** Used to pass data from the controller to the view (HTML template).
- **View Names:** Returning "welcome-page" or "event-page" tells Spring to render those templates.
- **Dependency Injection:** WelcomeService is injected into the controller to separate business logic from request handling.

### MockMvcApplication
- **Spring Boot Application:** This is the "main class" that starts your project.
- **@SpringBootApplication:** Combines configuration, auto-setup, and component scanning.
- **SpringApplication.run():** Actually starts the application and embedded server.
- **Purpose:** Without this class, your Spring Boot app won’t launch.

### MockMvcApplicationTests 
- **@SpringBootTest:** Boots up the entire Spring context for testing.
- **contextLoads() Test:** A simple test that ensures the application starts correctly.
- **Purpose:** This is often the first test in a Spring Boot project to confirm basic setup.

 #### Example Output when running tests:
```
MockMvcApplicationTests ✔
    contextLoads ✔
```

### WelcomeAppTest
- **MockMvc:** Lets you test controllers without starting a real server.
- **@SpringBootTest + @AutoConfigureMockMvc:** Boots the app context and configures MockMvc automatically.
- **Assertions:**
  - `status().isOk()`: Checks HTTP 200 response.
  - `model().attribute(...)`: Verifies model attributes passed to the view.
  - `view().name(...)`: Ensures the correct view template is returned.
- **print():** Prints request/response details to the console for debugging.

#### Example Output when running tests:
```
WelcomeAppTest ✔
    testWelcome ✔
    testWelcomeToEvent ✔
```



### WelcomeControllerSliceTest
- **Slice Testing (`@WebMvcTest`):** Focuses only on the web layer (controllers) without loading the full application context.
- **@MockitoBean:** Replaces real beans with mocks, so you can control service behavior.
- **MockMvc:** Simulates HTTP requests and verifies responses.
- **Difference from @SpringBootTest:**
  - `@SpringBootTest:` Loads the entire application context (integration test).
  - `@WebMvcTest:` Loads only the controller layer (slice test).

#### Example Output when running tests:
```
WelcomeControllerSliceTest ✔
    testWelcome_Slice ✔
```
---

