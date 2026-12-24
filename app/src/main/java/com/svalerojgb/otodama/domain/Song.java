package com.svalerojgb.otodama.domain;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Song {
    private Long id;
    private String contentType;
    private LocalDate createAt;

    private String title;
    private String artistName;
    private String personalizedName;
    private String albumTitle;
    private String coverUrl;
    private String previewUrl;
    private String externalUrl;
    private Integer durationSeconds;
    private Float reputationRating;
    private Boolean isPublic;
    private LocalDate releaseDate;

    private Long userId;
    private Long emotionId;
    private Long spotId;

    private  UserSummary user;
    private EmotionSummary emotion;
    private List<SpotSummary> spots;



}
