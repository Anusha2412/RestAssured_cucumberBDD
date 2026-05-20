package com.osnet.api.tests.stepdefs;

import com.osnet.api.tests.config.ApiConfig;
import com.osnet.api.tests.utils.RequestSpecFactory;
import com.osnet.api.tests.utils.ScenarioContext;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;


public class StationLogStepDefs {

    private final ScenarioContext ctx;

    public StationLogStepDefs(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @When("I request the log for that station")
    public void iRequestTheLogForThatStation() {
        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .pathParam("stationId", ctx.getCurrentStationId())
                .accept("text/plain, application/xml")   // API returns either
                .when()
                .get(ApiConfig.STATION_ID_LOG_PATH);
        ctx.setResponse(response);
    }
}
