package com.scorestream.series.service.impl;

import com.scorestream.series.constant.message.ValidationMessages;
import com.scorestream.series.dto.request.CreateSeriesRequest;
import com.scorestream.series.dto.request.UpdateSeriesRequest;
import com.scorestream.series.dto.request.UpdateSeriesStatusRequest;
import com.scorestream.series.dto.response.SeriesResponse;
import com.scorestream.series.entity.Series;
import com.scorestream.series.enums.SeriesFormat;
import com.scorestream.series.enums.SeriesStatus;
import com.scorestream.series.exception.BadRequestException;
import com.scorestream.series.exception.ConflictException;
import com.scorestream.series.exception.ExceptionFactory;
import com.scorestream.series.mapper.SeriesMapper;
import com.scorestream.series.repository.SeriesRepository;
import com.scorestream.series.service.SeriesService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SeriesServiceImpl implements SeriesService {

    private final SeriesRepository seriesRepository;
    private final SeriesMapper seriesMapper;

    @Override
    @Transactional
    public SeriesResponse createSeries(CreateSeriesRequest request) {
        validateDuplicateSeries(request.name(), request.season());
        validateDateRange(request.startDate(), request.endDate());

        Series series = seriesMapper.toEntity(request);

        series.updateBasicInformation(
                request.name(),
                request.shortName(),
                parseSeriesFormat(request.format()),
                request.season(),
                request.country()
        );

        series.updateSchedule(
                request.startDate(),
                request.endDate()
        );

        if (request.description() != null) {
            series.updateDescription(request.description());
        }

        Series savedSeries = seriesRepository.save(series);
        return seriesMapper.toResponse(savedSeries);
    }

    @Override
    public SeriesResponse getSeriesById(Long id) {
        Series series = findSeriesById(id);
        return seriesMapper.toResponse(series);
    }

    @Override
    public Page<SeriesResponse> getAllSeries(Pageable pageable) {
        return seriesRepository.findAll(pageable)
                .map(seriesMapper::toResponse);
    }

    @Override
    @Transactional
    public SeriesResponse updateSeries(Long id, UpdateSeriesRequest request) {
        Series series = findSeriesById(id);

        String resolvedName = request.name() != null ? request.name() : series.getName();
        String resolvedSeason = request.season() != null ? request.season() : series.getSeason();

        if (request.name() != null || request.season() != null) {
            validateDuplicateSeriesForUpdate(id, resolvedName, resolvedSeason);
        }

        if (request.startDate() != null || request.endDate() != null) {
            validateDateRange(
                    request.startDate() != null ? request.startDate() : series.getStartDate(),
                    request.endDate() != null ? request.endDate() : series.getEndDate()
            );
        }

        series.updateBasicInformation(
                request.name() != null ? request.name() : series.getName(),
                request.shortName() != null ? request.shortName() : series.getShortName(),
                request.format() != null ? parseSeriesFormat(request.format()) : series.getFormat(),
                request.season() != null ? request.season() : series.getSeason(),
                request.country() != null ? request.country() : series.getCountry()
        );

        series.updateSchedule(
                request.startDate() != null ? request.startDate() : series.getStartDate(),
                request.endDate() != null ? request.endDate() : series.getEndDate()
        );

        if (request.description() != null) {
            series.updateDescription(request.description());
        }

        Series updatedSeries = seriesRepository.save(series);
        return seriesMapper.toResponse(updatedSeries);
    }

    @Override
    @Transactional
    public void updateSeriesStatus(Long id, UpdateSeriesStatusRequest request) {
        Series series = findSeriesById(id);
        series.updateStatus(parseSeriesStatus(request.status()));
        seriesRepository.save(series);
    }

    private Series findSeriesById(Long id) {
        return seriesRepository.findById(id)
                .orElseThrow(ExceptionFactory::seriesNotFound);
    }

    private void validateDuplicateSeries(String name, String season) {
        if (seriesRepository.existsByNameIgnoreCaseAndSeasonIgnoreCase(name.trim(), season.trim())) {
            throw new ConflictException(
                    com.scorestream.series.constant.message.ErrorMessages.DUPLICATE_SERIES_NAME_SEASON
            );
        }
    }

    private void validateDuplicateSeriesForUpdate(Long id, String name, String season) {
        if (seriesRepository.existsByNameIgnoreCaseAndSeasonIgnoreCaseAndIdNot(
                name.trim(),
                season.trim(),
                id
        )) {
            throw new ConflictException(
                    com.scorestream.series.constant.message.ErrorMessages.DUPLICATE_SERIES_NAME_SEASON
            );
        }
    }

    private void validateDateRange(java.time.LocalDate startDate, java.time.LocalDate endDate) {
        if (startDate != null && endDate != null && endDate.isBefore(startDate)) {
            throw new BadRequestException(ValidationMessages.INVALID_DATE_RANGE);
        }
    }

    private SeriesFormat parseSeriesFormat(String format) {
        try {
            return SeriesFormat.valueOf(format.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_FORMAT);
        }
    }

    private SeriesStatus parseSeriesStatus(String status) {
        try {
            return SeriesStatus.valueOf(status.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_STATUS);
        }
    }
}