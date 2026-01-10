package com.self.authentication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {

    private int status;     // HTTP status code
    private String message;
    private T data;

    public ApiResponse(int status, String message) {
        this(status, message, null);
    }
}

