package com.osnet.api.tests.stepdefs;

import com.osnet.api.tests.config.ApiConfig;
import com.osnet.api.tests.utils.RequestSpecFactory;
import com.osnet.api.tests.utils.ScenarioContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;


public class StationByIdStepDefs {

    private final ScenarioContext ctx;

    public StationByIdStepDefs(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    // When steps

    @When("I request details for that station")
    public void iRequestDetailsForThatStation() {
        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .pathParam("stationId", ctx.getCurrentStationId())
                .when()
                .get(ApiConfig.STATION_BY_ID_PATH);
        ctx.setResponse(response);
    }

    // Then steps

    @Then("the response stationId should equal {string}")
    public void theResponseStationIdShouldEqual(String expectedId) {
        String actualId = ctx.getResponse().jsonPath().getString("stationId");
        assertThat(actualId)
                .as("stationId in response")
                .isEqualToIgnoringCase(expectedId);
    }

    @Then("the response should contain a non-blank {string}")
    public void theResponseShouldContainANonBlankField(String fieldName) {
       Object value = ctx.getResponse().jsonPath().get(fieldName);
        assertThat(value)
                .as("Field '%s' should be present and non-null", fieldName)
                .isNotNull();
        assertThat(value.toString())
                .as("Field '%s' should not be blank", fieldName)
                .isNotBlank();
    }

    @Then("the station response should contain the coordinate fields:")
    public void theStationResponseShouldContainCoordinateFields(DataTable dataTable) {
       // List<String> fields = dataTable.asList();
        List<String> allRows = dataTable.asList();
        List<String> fields = allRows.subList(1, allRows.size());
        Map<String, Object> body = ctx.getResponse().jsonPath().getMap("$");
        for (String field : fields) {
            assertThat(body)
                    .as("Response should contain key '%s'", field)
                    .containsKey(field);
            assertThat(body.get(field))
                    .as("Value of '%s' should not be null", field)
                    .isNotNull();
        }
    }
}
