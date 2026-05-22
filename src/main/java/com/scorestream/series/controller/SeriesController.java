package com.scorestream.series.controller;

import com.scorestream.series.constant.api.ApiPaths;
import com.scorestream.series.constant.message.SuccessMessages;
import com.scorestream.series.dto.request.CreateSeriesRequest;
import com.scorestream.series.dto.request.UpdateSeriesRequest;
import com.scorestream.series.dto.request.UpdateSeriesStatusRequest;
import com.scorestream.series.dto.response.ApiResponse;
import com.scorestream.series.dto.response.SeriesResponse;
import com.scorestream.series.service.SeriesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.SERIES)
@RequiredArgsConstructor
public class SeriesController {

    private final SeriesService seriesService;

    @PostMapping
    public ApiResponse<SeriesResponse> createSeries(@Valid @RequestBody CreateSeriesRequest request) {
        return ApiResponse.success(seriesService.createSeries(request), SuccessMessages.CREATED);
    }

    @GetMapping(ApiPaths.SERIES_BY_ID)
    public ApiResponse<SeriesResponse> getSeriesById(@PathVariable Long id) {
        return ApiResponse.success(seriesService.getSeriesById(id));
    }

    @GetMapping
    public ApiResponse<Page<SeriesResponse>> getAllSeries(Pageable pageable) {
        return ApiResponse.success(seriesService.getAllSeries(pageable));
    }

    @PutMapping(ApiPaths.SERIES_BY_ID)
    public ApiResponse<SeriesResponse> updateSeries(@PathVariable Long id, @Valid @RequestBody UpdateSeriesRequest request) {
        return ApiResponse.success(seriesService.updateSeries(id, request), SuccessMessages.UPDATED);
    }

    @PatchMapping(ApiPaths.SERIES_STATUS)
    public ApiResponse<Void> updateSeriesStatus(@PathVariable Long id, @Valid @RequestBody UpdateSeriesStatusRequest request) {
        seriesService.updateSeriesStatus(id, request);
        return ApiResponse.success(null, SuccessMessages.UPDATED);
    }
}