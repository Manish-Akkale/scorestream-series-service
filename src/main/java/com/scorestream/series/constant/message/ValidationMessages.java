package com.scorestream.series.constant.message;

public final class ValidationMessages {

    private ValidationMessages() {
    }

    /*
     * =========================================
     * COMMON
     * =========================================
     */

    public static final String REQUIRED = "is required";
    public static final String MUST_NOT_BE_BLANK = "must not be blank";
    public static final String MUST_NOT_BE_NULL = "must not be null";
    public static final String MUST_NOT_BE_EMPTY = "must not be empty";
    public static final String INVALID_ID = "Invalid id";
    public static final String INVALID_STATUS = "Invalid status";
    public static final String INVALID_FORMAT = "Invalid format";
    public static final String INVALID_DATE_RANGE = "End date cannot be before start date";

    /*
     * =========================================
     * SERIES
     * =========================================
     */

    public static final String SERIES_NAME_REQUIRED = "Series name is required";
    public static final String SERIES_NAME_MAX = "Series name must not exceed 150 characters";
    public static final String SERIES_SHORT_NAME_REQUIRED = "Short name is required";
    public static final String SERIES_SHORT_NAME_MAX = "Short name must not exceed 50 characters";
    public static final String SERIES_FORMAT_REQUIRED = "Format is required";
    public static final String SERIES_FORMAT_MAX = "Format must not exceed 30 characters";
    public static final String SERIES_SEASON_REQUIRED = "Season is required";
    public static final String SERIES_SEASON_MAX = "Season must not exceed 20 characters";
    public static final String SERIES_COUNTRY_MAX = "Country must not exceed 100 characters";
    public static final String SERIES_START_DATE_REQUIRED = "Start date is required";
    public static final String SERIES_END_DATE_REQUIRED = "End date is required";
    public static final String SERIES_DESCRIPTION_MAX = "Description must not exceed 1000 characters";
    public static final String SERIES_STATUS_REQUIRED = "Status is required";
    public static final String SERIES_STATUS_MAX = "Status must not exceed 30 characters";
}