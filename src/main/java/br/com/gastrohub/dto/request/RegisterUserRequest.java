package br.com.gastrohub.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record RegisterUserRequest(
        @NotEmpty(message = "Name is required")
        String name,
        @NotEmpty(message = "Email is required")
        String email,
        @NotEmpty(message = "Login is required")
        String login,
        @NotEmpty(message = "Password is required")
        String password,
        @NotEmpty(message = "Address is required")
        String address
) {
}
