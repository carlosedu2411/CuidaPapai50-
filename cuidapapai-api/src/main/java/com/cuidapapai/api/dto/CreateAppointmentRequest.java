package com.cuidapapai.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAppointmentRequest {

    @NotBlank (message = "O campo título é obrigatório")
    private String title;
    private String subtitle;

    @NotBlank (message = "O campo data é obrigatório")
    private String date;

    @JsonProperty("event_datetime")
    private OffsetDateTime eventDatetime;

    @JsonProperty("color_hex")
    private String colorHex;
}
