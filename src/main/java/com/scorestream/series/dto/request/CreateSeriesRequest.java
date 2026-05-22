package com.scorestream.series.dto.request;

import com.scorestream.series.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateSeriesRequest(

        @NotBlank(message = ValidationMessages.SERIES_NAME_REQUIRED)
        @Size(max = 150, message = ValidationMessages.SERIES_NAME_MAX)
        String name,

        @NotBlank(message = ValidationMessages.SERIES_SHORT_NAME_REQUIRED)
        @Size(max = 50, message = ValidationMessages.SERIES_SHORT_NAME_MAX)
        String shortName,

        @NotBlank(message = ValidationMessages.SERIES_FORMAT_REQUIRED)
        @Size(max = 30, message = ValidationMessages.SERIES_FORMAT_MAX)
        String format,

        @NotBlank(message = ValidationMessages.SERIES_SEASON_REQUIRED)
        @Size(max = 20, message = ValidationMessages.SERIES_SEASON_MAX)
        String season,

        @Size(max = 100, message = ValidationMessages.SERIES_COUNTRY_MAX)
        String country,

        @NotNull(message = ValidationMessages.SERIES_START_DATE_REQUIRED)
        LocalDate startDate,

        @NotNull(message = ValidationMessages.SERIES_END_DATE_REQUIRED)
        LocalDate endDate,

        @Size(max = 1000, message = ValidationMessages.SERIES_DESCRIPTION_MAX)
        String description
) {
}