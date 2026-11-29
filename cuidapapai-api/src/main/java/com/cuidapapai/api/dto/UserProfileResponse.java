package com.cuidapapai.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileResponse {
    private String id;
    private String name;

    @JsonProperty("short_name")
    private String shortName;

    private String role;
    private UserPreferencesDto preferences;
    private List<String> conditions;
    private List<Map<String, String>> medications;
}
