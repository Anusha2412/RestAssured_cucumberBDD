package com.osnet.api.tests.stepdefs;

import com.osnet.api.tests.config.ApiConfig;
import com.osnet.api.tests.utils.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import static org.assertj.core.api.Assertions.assertThat;


public class CommonStepDefs {

    private final ScenarioContext ctx;
    private static final Logger log = LoggerFactory.getLogger(StationsListStepDefs.class);


    public CommonStepDefs(ScenarioContext ctx) {
        this.ctx = ctx;
    }


    @Given("the OS Net API is available")
    public void theOsNetApiIsAvailable() {
        assertThat(ApiConfig.BASE_URL)
                .as("BASE_URL must be configured")
                .isNotBlank();
    }


    @Given("a known station ID {string}")
    public void aKnownStationId(String stationId) {
       // log.info("Using known station ID from config: {}", ApiConfig.KNOWN_STATION_ID);
       // ctx.setCurrentStationId(ApiConfig.KNOWN_STATION_ID);  // pulls from config
        ctx.setCurrentStationId(stationId);
    }


    @Given("an unknown station ID {string}")
    public void anUnknownStationId(String stationId) {
        ctx.setCurrentStationId(stationId);
    }


    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatus) {
        Response response = ctx.getResponse();
        assertThat(response).as("No response captured – was a When step executed?").isNotNull();
        assertThat(response.getStatusCode())
                .as("Expected HTTP %d but received %d. Body: %s",
                        expectedStatus, response.getStatusCode(), response.getBody().asString())
                .isEqualTo(expectedStatus);
    }


    @Then("the response status code should be {int} or {int}")
    public void theResponseStatusCodeShouldBeOneOf(int status1, int status2) {
        Response response = ctx.getResponse();
        assertThat(response).as("No response captured – was a When step executed?").isNotNull();
        int actual = response.getStatusCode();
        assertThat(actual)
                .as("Expected HTTP %d or %d but received %d. Body: %s",
                        status1, status2, actual, response.getBody().asString())
                .isIn(status1, status2);

       // assertThat(response.getStatusCode()).isIn(status1,status2);
    }

    @Then("the Content-Type header should be one of {string}, {string}, {string}")
    public void theContentTypeHeaderShouldBeOneOfThree(String type1, String type2, String type3) {
        String contentType = ctx.getResponse().getContentType();
        assertThat(contentType)
                .as("Content-Type header should be '%s', '%s' or '%s' but was '%s'",
                        type1, type2, type3, contentType)
                .satisfiesAnyOf(
                        ct -> assertThat(ct).containsIgnoringCase(type1),
                        ct -> assertThat(ct).containsIgnoringCase(type2),
                        ct -> assertThat(ct).containsIgnoringCase(type3)
                );
    }

    @Then("the response body should not be empty")
    public void theResponseBodyShouldNotBeEmpty() {
        String body = ctx.getResponse().getBody().asString();
        assertThat(body).as("Response body").isNotBlank();
    }


}
