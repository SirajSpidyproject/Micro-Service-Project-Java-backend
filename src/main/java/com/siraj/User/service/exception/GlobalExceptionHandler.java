package com.siraj.User.service.exception;

import com.siraj.User.service.playload.response.ExceptionRespose;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionRespose> ExceptionHandler(Exception ex, WebRequest req){

        ExceptionRespose response = new ExceptionRespose(
          ex.getMessage(), req.getDescription(false), LocalDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
}
