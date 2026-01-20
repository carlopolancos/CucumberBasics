package stepdefinitions;

import io.cucumber.java.*;

public class Hooks {

    @Before("@staging")
    public void setUp() {
        System.out.println("@Before Hook - Launching browser @staging");
    }

    @After("@staging")
    public void tearDown() {
        System.out.println("@After Hook - Quitting browser @staging");
    }

//    @BeforeAll
//    public static void beforeAll() {
//        System.out.println("@BeforeAll - Creating Database Connection");
//    }
//
//    @Before(order = 0)
//    public void setUp() {
//        System.out.println("@Before Hook0 - Launching browser");
//    }
//
//    @Before(order = 1)
//    public void setUp1() {
//        System.out.println("@Before Hook1 - Launching browser");
//    }
//
//    @BeforeStep
//    public void beforeStep() {
//        System.out.println("@Before Step - Adding a log");
//    }
//
//    @AfterStep
//    public void afterStep() {
//        System.out.println("@After Step - Deleting a log");
//    }
//
//    @After(order = 1)
//    public void tearDown() {
//        System.out.println("@After Hook1 - Quitting browser");
//    }
//
//    @After(order = 0)
//    public void tearDown1() {
//        System.out.println("@After Hook0 - Quitting browser");
//    }
//
//    @AfterAll
//    public static void afterAll() {
//        System.out.println("@AfterAll - Closing Database Connection");
//    }
}
