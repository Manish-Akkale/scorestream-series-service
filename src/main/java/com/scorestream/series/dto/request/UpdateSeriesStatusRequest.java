package com.scorestream.series.dto.request;

import com.scorestream.series.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateSeriesStatusRequest(

        @NotBlank(message = ValidationMessages.SERIES_STATUS_REQUIRED)
        @Size(max = 30, message = ValidationMessages.SERIES_STATUS_MAX)
        String status
) {
}