package com.cuidapapai.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record PasswordRecoveryRequest(
        @NotBlank (message = "O campo email é obrigatório")
        @Email (message = "O campo email deve ser um endereço de email válido") 
        String email
) {
}
