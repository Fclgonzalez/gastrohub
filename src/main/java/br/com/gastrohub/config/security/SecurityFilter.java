package br.com.gastrohub.config.security;

import br.com.gastrohub.exception.InvalidTokenException;
import br.com.gastrohub.service.UserService;
import br.com.gastrohub.service.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.util.Strings;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final UserService userService;
    private ObjectMapper objectMapper = new ObjectMapper();

    public SecurityFilter(TokenService tokenService, UserService userService) {
        this.tokenService = tokenService;
        this.userService = userService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String authorizedHeader = request.getHeader("Authorization");
            if (Strings.isNotEmpty(authorizedHeader) && authorizedHeader.startsWith("Bearer ")) {
                String token = authorizedHeader.substring(7);
                String email = tokenService.validateToken(token);
                UserDetails user = userService.loadUserByUsername(email);
                Authentication authenticationToken = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
            filterChain.doFilter(request, response);
        } catch (InvalidTokenException e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/problem+json");

            Map<String, Object> body = new LinkedHashMap<>();
            body.put("detail", e.getMessage());
            body.put("instance", request.getRequestURI());
            body.put("status", HttpStatus.UNAUTHORIZED.value());
            body.put("title", "Token inválido");
            body.put("timestamp", Instant.now().toString());

            String json = objectMapper.writeValueAsString(body);
            response.getWriter().write(json);
            response.getWriter().flush();
        }
    }
}
