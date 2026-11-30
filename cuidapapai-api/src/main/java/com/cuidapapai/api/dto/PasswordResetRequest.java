package com.cuidapapai.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PasswordResetRequest(
        @NotBlank (message = "O campo email é obrigatório")
        @Email (message = "O campo email deve ser um endereço de email válido")
        String email,

        @NotBlank (message = "O campo código é obrigatório")
        @Pattern(regexp = "\\d{6}", message = "O campo código deve conter exatamente 6 dígitos")
        String code,

        @NotBlank (message = "O campo nova senha é obrigatório")
        @Size(min = 6 , message = "O campo nova senha deve ter no mínimo 6 caracteres")
        String newPassword
) {
}
