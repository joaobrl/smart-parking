package br.com.smart_parking.notification.api.rest.handler;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ErrorResponseDto(
        @JsonProperty("status") int status,
        @JsonProperty("erro") String error,
        @JsonProperty("mensagem") String message,
        @JsonProperty("campos") List<FieldErrorDto> fields,
        @JsonProperty("data_hora") LocalDateTime timestamp
) {

    public record FieldErrorDto(
            @JsonProperty("campo") String field,
            @JsonProperty("mensagem") String message
    ) {
    }
}
