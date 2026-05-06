package br.com.gastrohub.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ChangePasswordRequest(@NotBlank String currentPass,
                                    @NotBlank String newPass,
                                    @NotBlank String newPassConfirm) {
}
