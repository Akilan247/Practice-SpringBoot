package com.akilan.practice.DtoPractice.Exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalTime;

@Data
@AllArgsConstructor
public class ExceptionResponse {

    private LocalTime localTime;
    private String message;

}
