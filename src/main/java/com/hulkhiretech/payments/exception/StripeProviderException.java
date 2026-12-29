package com.hulkhiretech.payments.exception;

import org.springframework.http.HttpStatus;

import lombok.Data;

/**
 * Unchecked exception for Stripe provider errors.
 * This exception is thrown when an error occurs during payment processing with the Stripe provider.
 */
@Data
public class StripeProviderException extends RuntimeException {

    private final String errorCode;
    private final String errorMessage;
    private final HttpStatus httpStatus;

    /**
     * Constructor with error code, message, and HTTP status.
     *
     * @param errorCode    the error code
     * @param errorMessage the error message
     * @param httpStatus   the HTTP status to return
     */
    public StripeProviderException(String errorCode, String errorMessage, HttpStatus httpStatus) {
        super(errorMessage);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.httpStatus = httpStatus;
    }
}
