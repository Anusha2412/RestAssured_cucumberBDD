package com.osnet.api.tests.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;


public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.printf("%n[START] %s%n", scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        System.out.printf("[END]   %s → %s%n%n", scenario.getName(), scenario.getStatus());
    }
}
