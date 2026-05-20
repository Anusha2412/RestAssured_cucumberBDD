package com.osnet.api.tests.utils;

import io.restassured.response.Response;


public class ScenarioContext {


    private Response response;
    private String currentStationId;

    public Response getResponse() {
        return response;
    }
    public void setResponse(Response response) {
        this.response = response;
    }
    public String getCurrentStationId() {
        return currentStationId;
    }
    public void setCurrentStationId(String currentStationId) {
        this.currentStationId = currentStationId;
    }
}
