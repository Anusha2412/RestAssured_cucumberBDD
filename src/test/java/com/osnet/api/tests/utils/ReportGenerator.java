package com.osnet.api.tests.utils;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import net.masterthought.cucumber.presentation.PresentationMode;

import java.io.File;
import java.util.List;

/**
 * Generates rich HTML reports from the Cucumber JSON output produced by the test run.
 *
 * Usage (standalone, after tests have run):
 *   java -cp ... com.osnet.api.tests.utils.ReportGenerator
 *
 * Or call {@link #generate()} directly from a JUnit AfterAll hook or Maven lifecycle.
 */
public class ReportGenerator {

    private static final String PROJECT_NAME    = "OS Net API Tests";
    private static final String JSON_INPUT_PATH = "target/cucumber-reports/cucumber.json";
    private static final String HTML_OUTPUT_DIR = "target/cucumber-html-reports";

    public static void main(String[] args) throws Exception {
        generate();
    }

    public static void generate() throws Exception {
        File reportOutputDirectory = new File(HTML_OUTPUT_DIR);

        List<String> jsonFiles = List.of(JSON_INPUT_PATH);

        Configuration config = new Configuration(reportOutputDirectory, PROJECT_NAME);

        // Optional: flip to PARALLEL_TESTING if you run scenarios in parallel
        config.addPresentationModes(PresentationMode.RUN_WITH_JENKINS);
        config.setNotFailingStatuses(java.util.Collections.emptySet());

        // Build badges / classification
        config.addClassifications("Environment", System.getProperty("env", "test"));
        config.addClassifications("Browser",     "N/A – API tests");
        config.addClassifications("Branch",      System.getProperty("git.branch", "unknown"));

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, config);
        reportBuilder.generateReports();

        System.out.println(">>> Cucumber HTML report written to: " + reportOutputDirectory.getAbsolutePath());
    }
}
