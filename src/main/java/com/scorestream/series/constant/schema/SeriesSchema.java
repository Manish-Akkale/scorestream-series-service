package com.scorestream.series.constant.schema;

public final class SeriesSchema {

    private SeriesSchema() {
    }

    public static final String TABLE_NAME = "series";

    public static final String COL_NAME = "name";
    public static final String COL_SHORT_NAME = "short_name";
    public static final String COL_FORMAT = "format";
    public static final String COL_SEASON = "season";
    public static final String COL_COUNTRY = "country";
    public static final String COL_STATUS = "status";
    public static final String COL_START_DATE = "start_date";
    public static final String COL_END_DATE = "end_date";
    public static final String COL_DESCRIPTION = "description";
    public static final String COL_IS_FEATURED = "is_featured";
    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    public static final String UK_EXTERNAL_REF_ID = "uk_series_external_ref_id";
    public static final String UK_NAME_SEASON = "uk_series_name_season";

    public static final String IDX_NAME = "idx_series_name";
    public static final String IDX_STATUS = "idx_series_status";
    public static final String IDX_FORMAT = "idx_series_format";
    public static final String IDX_SEASON = "idx_series_season";
    public static final String IDX_ACTIVE = "idx_series_active";
}