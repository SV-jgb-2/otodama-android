package com.svalerojgb.otodama.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SpotSummary {
    private Long id;
    private String name;
    private String city;
}
