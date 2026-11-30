package com.cuidapapai.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCareTaskRequest {

    @NotBlank (message = "O campo categoria é obrigatório")
    private String category;

    @NotBlank (message = "O campo título é obrigatório")
    private String title;

    private String subtitle;

    @JsonProperty("color_hex")
    private String colorHex;

    @JsonProperty("task_date")
    private LocalDate taskDate;
}
