package com.scorestream.series.repository;

import com.scorestream.series.entity.Series;
import org.springframework.stereotype.Repository;

@Repository
public interface SeriesRepository extends BaseRepository<Series, Long> {

    boolean existsByNameIgnoreCaseAndSeasonIgnoreCase(String name, String season);

    boolean existsByNameIgnoreCaseAndSeasonIgnoreCaseAndIdNot(String name, String season, Long id);
}