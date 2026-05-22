package com.scorestream.series.dto.request;

import com.scorestream.series.constant.message.ValidationMessages;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record UpdateSeriesRequest(

        @Size(max = 150, message = ValidationMessages.SERIES_NAME_MAX)
        String name,

        @Size(max = 50, message = ValidationMessages.SERIES_SHORT_NAME_MAX)
        String shortName,

        @Size(max = 30, message = ValidationMessages.SERIES_FORMAT_MAX)
        String format,

        @Size(max = 20, message = ValidationMessages.SERIES_SEASON_MAX)
        String season,

        @Size(max = 100, message = ValidationMessages.SERIES_COUNTRY_MAX)
        String country,

        LocalDate startDate,
        LocalDate endDate,

        @Size(max = 1000, message = ValidationMessages.SERIES_DESCRIPTION_MAX)
        String description
) {
}