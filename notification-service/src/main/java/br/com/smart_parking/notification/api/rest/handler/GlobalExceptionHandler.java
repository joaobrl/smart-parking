package br.com.smart_parking.notification.api.rest.handler;

import br.com.smart_parking.notification.core.domain.exception.BusinessException;
import br.com.smart_parking.notification.core.domain.exception.IntegrationException;
import br.com.smart_parking.notification.core.domain.exception.NotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNotFound(NotFoundException ex) {
        log.warn("Recurso não encontrado: {}", ex.getMessage());
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), List.of());
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponseDto> handleBusiness(BusinessException ex) {
        log.warn("Regra de negócio violada: {}", ex.getMessage());
        return build(HttpStatus.UNPROCESSABLE_CONTENT, ex.getMessage(), List.of());
    }

    @ExceptionHandler(IntegrationException.class)
    public ResponseEntity<ErrorResponseDto> handleIntegration(IntegrationException ex) {
        log.error("Falha na integração com outro serviço: status={}, mensagem={}", ex.getStatus(), ex.getMessage());
        HttpStatus status = HttpStatus.resolve(ex.getStatus());
        return build(status == null ? HttpStatus.BAD_GATEWAY : status, ex.getMessage(), List.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidation(MethodArgumentNotValidException ex) {
        List<ErrorResponseDto.FieldErrorDto> fields = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> new ErrorResponseDto.FieldErrorDto(error.getField(), error.getDefaultMessage()))
                .toList();
        log.warn("Requisição inválida: {} campo(s) com erro", fields.size());
        return build(HttpStatus.BAD_REQUEST, "Dados da requisição inválidos.", fields);
    }

    @ExceptionHandler({IllegalArgumentException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ErrorResponseDto> handleBadRequest(Exception ex) {
        log.warn("Parâmetro inválido: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), List.of());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDto> handleNotReadable(HttpMessageNotReadableException ex) {
        log.warn("Corpo da requisição ilegível: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, "Corpo da requisição inválido ou mal formatado.", List.of());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleUnexpected(Exception ex) {
        log.error("Erro inesperado ao processar a requisição", ex);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno. Tente novamente mais tarde.", List.of());
    }

    private ResponseEntity<ErrorResponseDto> build(HttpStatus status, String message, List<ErrorResponseDto.FieldErrorDto> fields) {
        var body = new ErrorResponseDto(status.value(), status.getReasonPhrase(), message, fields, LocalDateTime.now());
        return ResponseEntity.status(status).body(body);
    }
}
