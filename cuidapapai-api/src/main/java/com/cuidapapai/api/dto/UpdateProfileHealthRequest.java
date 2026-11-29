package com.cuidapapai.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProfileHealthRequest {

    @NotNull
    private List<@NotBlank String> conditions;

    @NotNull
    @Valid
    private List<MedicationEntry> medications;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MedicationEntry {
        @NotBlank
        private String name;

        @NotBlank
        private String repeat;

        @NotBlank
        private String times;
    }
}
