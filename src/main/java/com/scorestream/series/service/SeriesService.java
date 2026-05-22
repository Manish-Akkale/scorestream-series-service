package com.scorestream.series.service;

import com.scorestream.series.dto.request.CreateSeriesRequest;
import com.scorestream.series.dto.request.UpdateSeriesRequest;
import com.scorestream.series.dto.request.UpdateSeriesStatusRequest;
import com.scorestream.series.dto.response.SeriesResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SeriesService {

    SeriesResponse createSeries(CreateSeriesRequest request);

    SeriesResponse getSeriesById(Long id);

    Page<SeriesResponse> getAllSeries(Pageable pageable);

    SeriesResponse updateSeries(Long id, UpdateSeriesRequest request);

    void updateSeriesStatus(Long id, UpdateSeriesStatusRequest request);
}