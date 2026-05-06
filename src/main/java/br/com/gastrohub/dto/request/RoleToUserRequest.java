package br.com.gastrohub.dto.request;

import br.com.gastrohub.entity.RoleName;
import jakarta.validation.constraints.NotNull;

public record RoleToUserRequest(@NotNull RoleName roleName){
}
