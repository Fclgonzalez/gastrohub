package br.com.gastrohub.dto.response;

import br.com.gastrohub.entity.Role;

import java.util.Date;
import java.util.List;

public record UserResponse(Long id,
                           String name,
                           String email,
                           String login,
                           Date updatedAt,
                           String address,
                           List<Role> roles) {
}