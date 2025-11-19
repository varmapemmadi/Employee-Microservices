package org.micro.addressservice.exception;

import org.micro.addressservice.Dto.APIresponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> MethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> map = new HashMap<>();
        String message = ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        map.put("message", message);
        map.put("status", "false");
        return map;
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIresponse> ResourceNotFoundException(ResourceNotFoundException ex) {
        String message = ex.getMessage();
        APIresponse apiresponse = new APIresponse(message, false);
        return new ResponseEntity<>(apiresponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(APIException.class)
    public ResponseEntity<APIresponse> APIException(APIException ex) {
        String message = ex.getMessage();
        APIresponse apiresponse = new APIresponse(message, false);
        return new ResponseEntity<>(apiresponse, HttpStatus.BAD_REQUEST);
    }
}
