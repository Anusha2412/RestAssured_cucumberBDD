package com.osnet.api.tests.utils;

import com.osnet.api.tests.config.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;


public final class RequestSpecFactory {

    private static RequestSpecification requestSpec;

    private RequestSpecFactory() {}

    public static synchronized RequestSpecification getRequestSpec() {
        if (requestSpec == null) {
            requestSpec = new RequestSpecBuilder()
                    .setBaseUri(ApiConfig.BASE_URL)
                    .addQueryParam("key", ApiConfig.API_KEY)
                    .setAccept(ContentType.JSON)
                    .log(LogDetail.METHOD)
                    .log(LogDetail.URI)
                    .build();

            RestAssured.enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL);
        }
        return requestSpec;
    }
}
