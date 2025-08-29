package org.example.codingtest.base;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseApiResponse<T>{
    private String code;
    private String message;
    private T data;
}
