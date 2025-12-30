package com.example.CRUDdeVuelos.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter
@Setter
public class ApiResponse<T> {
    private boolean succes;
    private String message;
    private T data; //donde se pone el dato que se quiere devolver
    private LocalDateTime timeStamp;

    public ApiResponse(boolean succes, String message, T data){
        this.succes = succes;
        this.message = message;
        this.data = data;
        this.timeStamp = LocalDateTime.now();
    }
}
