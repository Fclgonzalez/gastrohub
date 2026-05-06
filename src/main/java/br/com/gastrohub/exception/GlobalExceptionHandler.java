package br.com.gastrohub.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TokenGenerationException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ProblemDetail handleTokenGenerationException(TokenGenerationException e, HttpServletRequest request) {
        return getProblemDetail(e, request, HttpStatus.INTERNAL_SERVER_ERROR,"Erro ao gerar token");
    }

    @ExceptionHandler(InvalidTokenException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ProblemDetail handleInvalidTokenException(InvalidTokenException e, HttpServletRequest request) {
        return getProblemDetail(e, request, HttpStatus.UNAUTHORIZED,"Token inválido");
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ProblemDetail handleUsernameNotFoundException(UsernameNotFoundException e, HttpServletRequest request) {
        return getProblemDetail(e, request, HttpStatus.NOT_FOUND,"Usuário não encontrado");
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ProblemDetail handleUsernameNotFoundException(ResourceNotFoundException e, HttpServletRequest request) {
        return getProblemDetail(e, request, HttpStatus.NOT_FOUND,"Recurso não encontrado");
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ProblemDetail handleEmailAlreadyExistsException(EmailAlreadyExistsException e, HttpServletRequest request) {
        return getProblemDetail(e, request, HttpStatus.CONFLICT,"Email já cadastrado");
    }

    @ExceptionHandler(InvalidPasswordException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetail handleInvalidPasswordException(InvalidPasswordException e, HttpServletRequest request) {
        return getProblemDetail(e, request, HttpStatus.BAD_REQUEST,"Erro ao gerar token");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail hsndleMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        var erros = ex.getFieldErrors().stream().map(ValidationErrors::new).toList();
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, erros.toString());
        pd.setTitle("Erro de Validação");
        pd.setInstance(URI.create(request.getRequestURI()));
        pd.setProperty("timestamp", Instant.now().toString());
        return pd;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleException(Exception ex, HttpServletRequest request) {
        return getProblemDetail(ex, request, HttpStatus.INTERNAL_SERVER_ERROR,"Erro");
    }

    private record ValidationErrors(String campo, String mensagem) {
        public ValidationErrors(FieldError erro) {
            this(erro.getField(), erro.getDefaultMessage());
        }
    }

    private static ProblemDetail getProblemDetail(Exception e, HttpServletRequest request, HttpStatus status, String title) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(status, e.getMessage());
        pd.setTitle(title);
        pd.setInstance(URI.create(request.getRequestURI()));
        pd.setProperty("timestamp", Instant.now().toString());
        return pd;
    }

}
