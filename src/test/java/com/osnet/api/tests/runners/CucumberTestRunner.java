package com.osnet.api.tests.runners;

import org.junit.platform.suite.api.*;


@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = "cucumber.plugin", value =
        "pretty," +
        "json:target/cucumber-reports/cucumber.json," +
        "html:target/cucumber-reports/cucumber.html," +
        "junit:target/cucumber-reports/cucumber.xml"
)
//Glue connects: Gherkin steps to Java methods
@ConfigurationParameter(key = "cucumber.glue", value = "com.osnet.api.tests.stepdefs")
@ConfigurationParameter(key = "cucumber.publish.enabled", value = "false")
public class CucumberTestRunner {

}
