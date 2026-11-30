package br.com.smart_parking.notification.core.domain.exception;

import lombok.Getter;

@Getter
public class IntegrationException extends RuntimeException {

    private final int status;

    public IntegrationException(int status, String message) {
        super(message);
        this.status = status;
    }
}
