package br.com.gastrohub.dto.response;

import java.util.Date;

public record RegisterUserResponse(
        String name,
        String email,
        String login,
        String address,
        Date updatedAt
) {
}
