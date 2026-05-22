package com.scorestream.series.mapper;

import com.scorestream.series.config.MapperConfiguration;
import com.scorestream.series.dto.request.CreateSeriesRequest;
import com.scorestream.series.dto.request.UpdateSeriesRequest;
import com.scorestream.series.dto.response.SeriesResponse;
import com.scorestream.series.entity.Series;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(config = MapperConfiguration.class)
public interface SeriesMapper {

    Series toEntity(CreateSeriesRequest request);

    @Mapping(
            target = "format",
            expression = "java(series.getFormat() != null ? series.getFormat().name() : null)"
    )
    @Mapping(
            target = "status",
            expression = "java(series.getStatus() != null ? series.getStatus().name() : null)"
    )
    SeriesResponse toResponse(Series series);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(UpdateSeriesRequest request, @MappingTarget Series series);
}