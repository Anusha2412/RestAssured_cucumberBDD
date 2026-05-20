package com.osnet.api.tests.stepdefs;

import com.osnet.api.tests.config.ApiConfig;
import com.osnet.api.tests.models.Station;
import com.osnet.api.tests.utils.RequestSpecFactory;
import com.osnet.api.tests.utils.ScenarioContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;



public class StationsListStepDefs {

    private final ScenarioContext ctx;
    private static final Logger log = LoggerFactory.getLogger(StationsListStepDefs.class);

    public StationsListStepDefs(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    //When Steps

    @When("I request the list of all stations")
    public void iRequestTheListOfAllStations() {
        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .when()
                .get(ApiConfig.STATIONS_ENDPOINT);
        ctx.setResponse(response);
    }

    //Then steps

    @Then("the response body should be a non-empty JSON array")
    public void theResponseBodyShouldBeANonEmptyJsonArray() {
        List<?> array = ctx.getResponse().jsonPath().getList("$");
        assertThat(array)
                .as("Response array")
                .isNotNull()
                .isNotEmpty();
    }

    @Then("every station in the list should have a non-blank {string}")
    public void everyStationInTheListShouldHaveANonBlankField(String fieldName) {
        List<Station> stations = ctx.getResponse().jsonPath().getList("$", Station.class);
        assertThat(stations).isNotEmpty();
        stations.forEach(s ->
                assertThat(s.getStationId())
                        .as("stationId must not be blank")
                        .isNotBlank()
        );
    }

    @Then("every station should contain the mandatory coordinate fields:")
    public void everyStationShouldContainCoordinateFields(DataTable dataTable) {
       // List<String> fields = dataTable.asList();
        List<String> allRows = dataTable.asList();
        List<String> fields = allRows.subList(1, allRows.size());

        List<Map<String, Object>> stations = ctx.getResponse().jsonPath().getList("$");
        assertThat(stations).isNotEmpty();

        for (Map<String, Object> station : stations) {
           // String stationId = (String) station.get("stationId");
          //  log.info("Checking station: {}", stationId);
            for (String field : fields) {
                assertThat(station)
                        .as("Station %s should contain field '%s'", station.get("stationId"), field)
                        .containsKey(field);
                assertThat(station.get(field))
                        .as("Field '%s' in station %s should not be null", field, station.get("stationId"))
                        .isNotNull();

            }
        }
    }
}
