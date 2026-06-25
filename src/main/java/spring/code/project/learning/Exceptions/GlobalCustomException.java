package spring.code.project.learning.Exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalCustomException {

    @ExceptionHandler(NoSuchElementException.class)
        public ResponseEntity<ApiError> handleNoSuchElementException(NoSuchElementException ex){
            ApiError error = ApiError.builder().status(HttpStatus.NOT_FOUND).message(ex.getMessage()).build();
            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegalArgumentException(IllegalArgumentException ex){
        ApiError error = ApiError.builder().status(HttpStatus.BAD_REQUEST).message(ex.getMessage()).build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

}
