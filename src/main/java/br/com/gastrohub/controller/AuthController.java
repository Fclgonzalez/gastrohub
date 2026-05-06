package br.com.gastrohub.controller;

import br.com.gastrohub.service.TokenService;
import br.com.gastrohub.dto.request.LoginRequest;
import br.com.gastrohub.dto.response.LoginResponse;
import br.com.gastrohub.entity.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Objects;

@Tag(name = "Auth Controller", description = "Endpoints relacionados à autenticação de usuários.")
@RestController
@RequestMapping("/v1/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;


    public AuthController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @Operation(summary = "Autenticar usuário", description = "Endpoint para autenticar um usuário e obter um token JWT válido para acesso aos recursos protegidos da API.")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(request.email(), request.password());
        Authentication authentication = authenticationManager.authenticate(authToken);

        String token = tokenService.generateToken((User) Objects.requireNonNull(authentication.getPrincipal()));
        return ResponseEntity.ok(new LoginResponse(token));
    }

}
