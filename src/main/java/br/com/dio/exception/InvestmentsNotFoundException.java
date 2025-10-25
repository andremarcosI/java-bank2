package br.com.dio.exception;

public class InvestmentsNotFoundException extends RuntimeException {
    public InvestmentsNotFoundException(String message) {
        super(message);
    }
}
