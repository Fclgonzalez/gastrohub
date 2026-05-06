package br.com.gastrohub.dto.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateUserRequest(@NotBlank String name,
                                @NotBlank String login,
                                @NotBlank String address) {
}
