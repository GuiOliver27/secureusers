package com.gui.secureusers.dto;

import jakarta.validation.constraints.*;

public record RegisterRequest(

        @NotBlank
        @Size(min = 3, max = 80)
        String name,

        @NotBlank
        @Email
        @Size(max = 120)
        String email,

        @NotBlank
        @Size(min = 8, max = 72)
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%&*!?]).+$",
                message = "A senha deve conter letra maiúscula, minúscula, número e caractere especial"
        )
        String password
) {
}