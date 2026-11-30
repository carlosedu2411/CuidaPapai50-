package com.cuidapapai.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    @NotBlank (message = "O campo nome é obrigatório")
    @Size (min = 3, max = 100, message = "O campo nome deve ter entre 3 e 100 caracteres")
    private String name;

    @JsonProperty("short_name")
    @Size (max = 50, message = "O campo nome curto deve ter no máximo 50 caracteres")
    private String shortName;

    @NotBlank (message = "O campo email é obrigatório")
    @Email (message = "O campo email deve ser um email válido")
    private String email;

    @NotBlank (message = "O campo senha é obrigatório")
    @Size (min = 6, message = "O campo senha deve ter pelo menos 6 caracteres")
    private String password;

    @NotBlank (message = "O campo role é obrigatório")
    private String role;
}
