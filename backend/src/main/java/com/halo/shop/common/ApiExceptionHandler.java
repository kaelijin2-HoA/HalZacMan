package com.halo.shop.common;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> business(IllegalArgumentException e){return response(HttpStatus.BAD_REQUEST,e.getMessage());}
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException e){return response(HttpStatus.BAD_REQUEST,"입력값을 확인해주세요.");}
    private ResponseEntity<Map<String,Object>> response(HttpStatus status,String message){Map<String,Object> body=new LinkedHashMap<>();body.put("timestamp",LocalDateTime.now());body.put("status",status.value());body.put("message",message);return ResponseEntity.status(status).body(body);}
}
