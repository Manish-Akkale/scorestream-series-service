package com.scorestream.series.entity;

import com.scorestream.series.constant.db.DbLength;
import com.scorestream.series.constant.schema.SeriesSchema;
import com.scorestream.series.enums.SeriesFormat;
import com.scorestream.series.enums.SeriesStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(
        name = SeriesSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = SeriesSchema.UK_EXTERNAL_REF_ID,
                        columnNames = SeriesSchema.COL_EXTERNAL_REF_ID
                ),
                @UniqueConstraint(
                        name = SeriesSchema.UK_NAME_SEASON,
                        columnNames = {
                                SeriesSchema.COL_NAME,
                                SeriesSchema.COL_SEASON
                        }
                )
        },
        indexes = {
                @Index(
                        name = SeriesSchema.IDX_NAME,
                        columnList = SeriesSchema.COL_NAME
                ),
                @Index(
                        name = SeriesSchema.IDX_STATUS,
                        columnList = SeriesSchema.COL_STATUS
                ),
                @Index(
                        name = SeriesSchema.IDX_FORMAT,
                        columnList = SeriesSchema.COL_FORMAT
                ),
                @Index(
                        name = SeriesSchema.IDX_SEASON,
                        columnList = SeriesSchema.COL_SEASON
                ),
                @Index(
                        name = SeriesSchema.IDX_ACTIVE,
                        columnList = SeriesSchema.COL_IS_ACTIVE
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class Series extends BaseEntity {

    @Column(
            name = SeriesSchema.COL_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String name;

    @Column(
            name = SeriesSchema.COL_SHORT_NAME,
            nullable = false,
            length = DbLength.SHORT_NAME
    )
    private String shortName;

    @Enumerated(EnumType.STRING)
    @Column(
            name = SeriesSchema.COL_FORMAT,
            nullable = false,
            length = DbLength.ENUM
    )
    private SeriesFormat format;

    @Column(
            name = SeriesSchema.COL_SEASON,
            nullable = false,
            length = DbLength.SEASON
    )
    private String season;

    @Column(
            name = SeriesSchema.COL_COUNTRY,
            length = DbLength.COUNTRY
    )
    private String country;

    @Enumerated(EnumType.STRING)
    @Column(
            name = SeriesSchema.COL_STATUS,
            nullable = false,
            length = DbLength.STATUS
    )
    private SeriesStatus status;

    @Column(name = SeriesSchema.COL_START_DATE)
    private LocalDate startDate;

    @Column(name = SeriesSchema.COL_END_DATE)
    private LocalDate endDate;

    @Column(
            name = SeriesSchema.COL_DESCRIPTION,
            length = DbLength.DESCRIPTION
    )
    private String description;

    @Column(
            name = SeriesSchema.COL_IS_FEATURED,
            nullable = false
    )
    private boolean featured;

    @Column(
            name = SeriesSchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    @Column(
            name = SeriesSchema.COL_EXTERNAL_REF_ID,
            nullable = false,
            unique = true,
            updatable = false
    )
    private UUID externalRefId;

    @PrePersist
    private void prePersistSeries() {
        if (this.externalRefId == null) {
            this.externalRefId = UUID.randomUUID();
        }

        if (this.status == null) {
            this.status = SeriesStatus.UPCOMING;
        }

        validateSeries();

        this.active = true;
    }

    @PreUpdate
    private void preUpdateSeries() {
        validateSeries();
    }

    public void updateBasicInformation(
            String name,
            String shortName,
            SeriesFormat format,
            String season,
            String country
    ) {
        this.name = name;
        this.shortName = shortName;
        this.format = format;
        this.season = season;
        this.country = country;
    }

    public void updateSchedule(
            LocalDate startDate,
            LocalDate endDate
    ) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void updateDescription(String description) {
        this.description = description;
    }

    public void updateStatus(SeriesStatus status) {
        this.status = status;
    }

    public void markFeatured() {
        this.featured = true;
    }

    public void removeFeatured() {
        this.featured = false;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    private void validateSeries() {
        if (this.name == null || this.name.isBlank()) {
            throw new IllegalStateException("Series name is required");
        }

        if (this.shortName == null || this.shortName.isBlank()) {
            throw new IllegalStateException("Series short name is required");
        }

        if (this.format == null) {
            throw new IllegalStateException("Series format is required");
        }

        if (this.season == null || this.season.isBlank()) {
            throw new IllegalStateException("Series season is required");
        }

        this.name = this.name.trim();
        this.shortName = this.shortName.trim();
        this.season = this.season.trim();

        if (this.country != null) {
            this.country = this.country.trim();
        }

        if (this.description != null) {
            this.description = this.description.trim();
        }

        if (this.startDate != null
                && this.endDate != null
                && this.endDate.isBefore(this.startDate)) {
            throw new IllegalStateException("End date cannot be before start date");
        }
    }
}