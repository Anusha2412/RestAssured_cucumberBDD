package com.osnet.api.tests.config;

public final class ApiConfig {

    public static final String BASE_URL = System.getProperty(
            "api.base.url", "https://api.os.uk/positioning/osnet/v1");
    //public static final String API_KEY = "5cOwPlj9Y1W1AWL4dPUcKWK7e3qWs2qK";
    public static final String API_KEY =
            System.getProperty("api.key", "5cOwPlj9Y1W1AWL4dPUcKWK7e3qWs2qK");

    public static final String STATIONS_ENDPOINT        = "/stations";
    public static final String STATION_BY_ID_PATH       = "/stations/{stationId}";
    public static final String STATION_ID_LOG_PATH      = "/stations/{stationId}/log";
    public static final String KNOWN_STATION_ID         = "ABEP";
    public static final String UNKNOWN_STATION_ID       = "ZZZZ";

    public static final String STATION_HEALTH_ENDPOINT  = "/stations/health";
    public static final String STATION_ID_HEALTH_PATH   = "/stations/{stationId}/health";
    public static final int CONNECTION_TIMEOUT_MS = 10_000;
    public static final int RESPONSE_TIMEOUT_MS   = 30_000;
    private ApiConfig() {}

}
