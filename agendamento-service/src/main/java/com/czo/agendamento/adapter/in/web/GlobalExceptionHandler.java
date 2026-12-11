package com.czo.agendamento.adapter.in.web;

import com.czo.agendamento.domain.exception.AcessoNegadoException;
import com.czo.agendamento.domain.exception.RecursoNaoEncontradoException;
import com.czo.agendamento.domain.exception.RegraDeNegocioException;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.TypeMismatchException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Map<Integer, String> TITULOS = Map.of(
            400, "Requisição inválida",
            401, "Não autenticado",
            403, "Acesso negado",
            404, "Recurso não encontrado",
            405, "Método não permitido",
            409, "Conflito de dados",
            415, "Tipo de conteúdo não suportado",
            422, "Regra de negócio violada",
            500, "Erro interno");

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ProblemDetail recursoNaoEncontrado(RecursoNaoEncontradoException ex) {
        return problema(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(RegraDeNegocioException.class)
    public ProblemDetail regraDeNegocio(RegraDeNegocioException ex) {
        return problema(HttpStatus.UNPROCESSABLE_CONTENT, ex.getMessage());
    }

    @ExceptionHandler(AcessoNegadoException.class)
    public ProblemDetail acessoNegado(AcessoNegadoException ex) {
        return problema(HttpStatus.FORBIDDEN, ex.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ProblemDetail perfilSemPermissao(AccessDeniedException ex) {
        return problema(HttpStatus.FORBIDDEN, "Seu perfil não tem permissão para executar esta operação");
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ProblemDetail credenciaisInvalidas(BadCredentialsException ex) {
        return problema(HttpStatus.UNAUTHORIZED, "Login ou senha inválidos");
    }

    @ExceptionHandler(AuthenticationException.class)
    public ProblemDetail naoAutenticado(AuthenticationException ex) {
        String detalhe = ex instanceof OAuth2AuthenticationException
                ? "Token inválido ou expirado. Faça login novamente em /auth/login"
                : "Autenticação necessária. Envie o token no header Authorization: Bearer <token>";
        return problema(HttpStatus.UNAUTHORIZED, detalhe);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail conflitoDeDados(DataIntegrityViolationException ex) {
        log.warn("Violação de integridade", ex);
        return problema(HttpStatus.CONFLICT, "A operação viola uma restrição de integridade dos dados");
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail erroInesperado(Exception ex) {
        log.error("Erro inesperado", ex);
        return problema(HttpStatus.INTERNAL_SERVER_ERROR, "Ocorreu um erro inesperado. Tente novamente mais tarde");
    }

    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body, HttpHeaders headers,
                                                             HttpStatusCode statusCode, WebRequest request) {
        ProblemDetail problema = body instanceof ProblemDetail pd ? pd : ProblemDetail.forStatus(statusCode);
        problema.setTitle(TITULOS.getOrDefault(statusCode.value(), problema.getTitle()));
        switch (ex) {
            case MethodArgumentNotValidException e -> {
                problema.setDetail("Um ou mais campos são inválidos");
                problema.setProperty("erros", errosDeCampo(e));
            }
            case HandlerMethodValidationException e -> problema.setDetail("Um ou mais parâmetros são inválidos");
            case HttpMessageNotReadableException e -> problema.setDetail(
                    "Corpo da requisição ausente ou com JSON inválido. Datas devem seguir o formato yyyy-MM-dd'T'HH:mm:ss");
            case MethodArgumentTypeMismatchException e -> problema.setDetail(
                    "O parâmetro '" + e.getName() + "' recebeu um valor inválido: '" + e.getValue() + "'");
            case TypeMismatchException e -> problema.setDetail("Valor inválido: '" + e.getValue() + "'");
            case NoResourceFoundException e -> problema.setDetail("A rota solicitada não existe");
            case HttpRequestMethodNotSupportedException e -> problema.setDetail(
                    "O método " + e.getMethod() + " não é suportado nesta rota");
            case HttpMediaTypeNotSupportedException e -> problema.setDetail(
                    "Content-Type não suportado. Use application/json");
            default -> {
            }
        }
        return super.handleExceptionInternal(ex, problema, headers, statusCode, request);
    }

    private static List<Map<String, String>> errosDeCampo(MethodArgumentNotValidException ex) {
        return ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> Map.of("campo", erro.getField(), "mensagem", String.valueOf(erro.getDefaultMessage())))
                .toList();
    }

    private static ProblemDetail problema(HttpStatus status, String detalhe) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(status, detalhe);
        problema.setTitle(TITULOS.getOrDefault(status.value(), status.getReasonPhrase()));
        return problema;
    }
}
