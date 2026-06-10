package com.dyashin.Product.Management.System.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
public class ApiResponse <T>{

    private boolean isError;

    private T data;

    private String message;
}
