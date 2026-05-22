package com.scorestream.series.constant.api;

public final class ApiPaths {

    private ApiPaths() {
    }

    public static final String API_V1 = "/api/v1";

    public static final String SERIES = API_V1 + "/series";
    public static final String SERIES_BY_ID = "/{id}";
    public static final String SERIES_STATUS = SERIES_BY_ID + "/status";
}