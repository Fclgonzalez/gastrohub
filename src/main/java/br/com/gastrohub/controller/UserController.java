package br.com.gastrohub.controller;

import br.com.gastrohub.dto.request.ChangePasswordRequest;
import br.com.gastrohub.dto.request.RegisterUserRequest;
import br.com.gastrohub.dto.request.RoleToUserRequest;
import br.com.gastrohub.dto.request.UpdateUserRequest;
import br.com.gastrohub.dto.response.RegisterUserResponse;
import br.com.gastrohub.dto.response.UserResponse;
import br.com.gastrohub.entity.User;
import br.com.gastrohub.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Tag(name = "User Controller", description = "Endpoints relacionados à gestão de usuários, incluindo registro, atualização de informações, alteração de senha e atribuição de papéis.")
@RestController
@RequestMapping("/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Registrar novo usuário", description = "Endpoint para registrar um novo usuário na plataforma. O endpoint recebe os dados do usuário, realiza as validações necessárias e, em caso de sucesso, retorna os detalhes do usuário registrado junto com o status HTTP 201 Created.")
    @ApiResponse(responseCode = "201", description = "Usuário registrado com sucesso")
    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> register(@Valid @RequestBody RegisterUserRequest request, UriComponentsBuilder uriBuilder) {
        RegisterUserResponse registered = userService.register(request);
        URI uri = uriBuilder.path("/{login}").buildAndExpand(registered.login()).toUri();
        return ResponseEntity.created(uri).body(registered);
    }

    @Operation(summary = "Obter informações de um usuário", description = "Endpoint para obter as informações de um usuário específico com base no nome fornecido. O endpoint retorna uma lista de objetos UserResponse contendo os detalhes do usuário correspondente ao nome fornecido.")
    @ApiResponse(responseCode = "200", description = "Informações do usuário obtidas com sucesso")
    @GetMapping("/{name}")
    public ResponseEntity<List<UserResponse>> getUserInfo(@PathVariable String name) {
        List<UserResponse> response = userService.getUserInfo(name);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Obter lista de usuários", description = "Endpoint para obter uma lista de todos os usuários registrados na plataforma. O endpoint retorna uma lista de objetos UserResponse contendo os detalhes de cada usuário.")
    @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers() {
        List<UserResponse> response = userService.getUsersList();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Atualizar informações do usuário", description = "Endpoint para atualizar as informações de um usuário autenticado. O endpoint recebe os dados atualizados do usuário, em caso de sucesso, retorna os detalhes do usuário atualizado junto com o status HTTP 200 OK.")
    @ApiResponse(responseCode = "200", description = "Informações do usuário atualizadas com sucesso")
    @PutMapping("/update")
    public ResponseEntity<RegisterUserResponse> updateUserInfo(@Valid @RequestBody UpdateUserRequest request,
                                                               @AuthenticationPrincipal User loggedUser) {
        RegisterUserResponse updated = userService.updateUserInfo(request, loggedUser);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Alterar senha do usuário", description = "Endpoint para alterar a senha de um usuário autenticado. O endpoint recebe a nova senha, realiza as validações necessárias e, em caso de sucesso, retorna o status HTTP 204 No Content indicando que a senha foi alterada com sucesso.")
    @ApiResponse(responseCode = "204", description = "Senha do usuário alterada com sucesso")
    @PatchMapping("/change-password")
    public ResponseEntity<RegisterUserResponse> changePassword(@Valid @RequestBody ChangePasswordRequest request,
                                                               @AuthenticationPrincipal User loggedUser) {
        userService.changePassword(request, loggedUser);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Deletar usuário", description = "Endpoint para deletar um usuário específico com base no ID fornecido. O endpoint realiza a exclusão do usuário correspondente ao ID fornecido e, em caso de sucesso, retorna o status HTTP 204 No Content indicando que o usuário foi deletado com sucesso.")
    @ApiResponse(responseCode = "204", description = "Usuário deletado com sucesso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Adicionar papel a um usuário", description = "Endpoint para adicionar um papel específico a um usuário com base no ID fornecido. O endpoint recebe os detalhes do papel a ser adicionado, realiza as validações necessárias e, em caso de sucesso, retorna os detalhes do usuário atualizado junto com o status HTTP 200 OK.")
    @ApiResponse(responseCode = "200", description = "Papel adicionado ao usuário com sucesso")
    @PatchMapping("add-role/{id}")
    public ResponseEntity<UserResponse> addRoleToUser(@PathVariable Long id, @Valid @RequestBody RoleToUserRequest request) {
        UserResponse updated = userService.addRoleToUser(id, request);
        return ResponseEntity.ok(updated);
    }
}
