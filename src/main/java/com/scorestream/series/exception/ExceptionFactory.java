package com.scorestream.series.exception;

import com.scorestream.series.constant.message.ErrorMessages;

public final class ExceptionFactory {

    private ExceptionFactory() {
    }

    public static ResourceNotFoundException seriesNotFound() {
        return new ResourceNotFoundException(ErrorMessages.SERIES_NOT_FOUND);
    }

    public static ConflictException duplicateSeriesNameSeason() {
        return new ConflictException(ErrorMessages.DUPLICATE_SERIES_NAME_SEASON);
    }
}