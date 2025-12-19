package org.example.test1.exception_dto;

import java.time.LocalDateTime;

public class ApiException {
    private int status;
    private String messageException;
    private LocalDateTime timestamp;

    public ApiException() {
    }

    public ApiException(int status, String messageException, LocalDateTime timestamp) {
        this.status = status;
        this.messageException = messageException;
        this.timestamp = timestamp;
    }

    public static ApiException error(int status, String message) {
        return new ApiException(status, message, LocalDateTime.now());
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessageException() {
        return messageException;
    }

    public void setMessageException(String messageException) {
        this.messageException = messageException;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
