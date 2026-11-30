package com.cuidapapai.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateMedicationRequest {

    @NotBlank  (message = "O campo nome é obrigatório")
    private String name;

    @NotBlank (message = "O campo dosagem é obrigatório")
    private String dosage;

    @NotBlank (message = "O campo hora é obrigatório")
    private String time;

    @JsonProperty("scheduled_time")
    private String scheduledTime;

    private String instructions;

    @JsonProperty("scheduled_date")
    private LocalDate scheduledDate;
}
