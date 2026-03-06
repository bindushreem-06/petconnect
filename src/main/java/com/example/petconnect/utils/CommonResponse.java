package com.example.petconnect.utils;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CommonResponse<T> {
    private boolean error;
    private String message;
    private T data;
}

