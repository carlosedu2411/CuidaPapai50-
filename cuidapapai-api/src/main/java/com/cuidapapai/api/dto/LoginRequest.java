package com.cuidapapai.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequest {

    @NotBlank (message = "O campo email é obrigatório")
    @Email (message = "O campo email deve ser um email válido")
    private String email;

    @NotBlank (message = "O campo senha é obrigatório")
    private String password;
}
