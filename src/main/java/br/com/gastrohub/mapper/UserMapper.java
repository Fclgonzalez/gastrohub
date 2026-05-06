package br.com.gastrohub.mapper;

import br.com.gastrohub.dto.request.RegisterUserRequest;
import br.com.gastrohub.dto.request.UpdateUserRequest;
import br.com.gastrohub.dto.response.RegisterUserResponse;
import br.com.gastrohub.dto.response.UserResponse;
import br.com.gastrohub.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "updatedAt", expression = "java(new java.util.Date())")
    User toEntity(RegisterUserRequest request);

    RegisterUserResponse toRegisterResponse(User user);
    UserResponse toUserResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "updatedAt", expression = "java(new java.util.Date())")
    void updateUserFromRequest(UpdateUserRequest request, @MappingTarget User user);
}