package com.marcio.ionicmc.resources.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.marcio.ionicmc.services.exception.AuthorizationException;
import com.marcio.ionicmc.services.exception.DataIntegrityException;
import com.marcio.ionicmc.services.exception.FileException;
import com.marcio.ionicmc.services.exception.ObjectNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice // indica que é um controlador de exceções
public class ResourceExceptionHandler {

    @ExceptionHandler(ObjectNotFoundException.class) // indica que é um método que trata a exceção ObjectNotFoundException
    public ResponseEntity<StandarError> objectNotFoundException(ObjectNotFoundException e, HttpServletRequest request) { // recebe a exceção como parâmetro
        // cria o objeto StandarError
        StandarError err = new StandarError(System.currentTimeMillis(), //
                HttpStatus.NOT_FOUND.value(), 
                "Not found", 
                e.getMessage(), 
                request.getRequestURI());
        
        // retorna o objeto StandarError com o código HTTP 200
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
    }

     @ExceptionHandler(DataIntegrityException.class) // indica que é um método que trata a exceção ObjectNotFoundException
    public ResponseEntity<StandarError> dataIntegrityException(DataIntegrityException e, HttpServletRequest request) { // recebe a exceção como parâmetro
        // cria o objeto StandarError
        StandarError err = new StandarError(System.currentTimeMillis(), //
                HttpStatus.BAD_REQUEST.value(), 
                "Data Integraty", 
                e.getMessage(), 
                request.getRequestURI());
        // retorna o objeto StandarError com o código HTTP 200
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class) // indica que é um método que trata a exceção ObjectNotFoundException
    public ResponseEntity<StandarError> methodArgumentNotValidException(MethodArgumentNotValidException e, HttpServletRequest request) { // recebe a exceção como parâmetro
        // cria o objeto StandarError
        ValidationError err = new ValidationError(
                System.currentTimeMillis(), //
                HttpStatus.UNPROCESSABLE_ENTITY.value(), 
                "Validation Error", 
                e.getMessage(), 
                request.getRequestURI());
        //percorre todos os erros de validação
        for(FieldError x: e.getBindingResult().getFieldErrors()) {
            err.addError(x.getField(), x.getDefaultMessage());
        }
        // retorna o objeto StandarError com o código HTTP 200
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(err); 
    }

    @ExceptionHandler(AuthorizationException.class) // indica que é um método que trata a exceção ObjectNotFoundException
    public ResponseEntity<StandarError> authorizationException(AuthorizationException e, HttpServletRequest request) { // recebe a exceção como parâmetro
        // cria o objeto StandarError
        StandarError err = new StandarError(System.currentTimeMillis(), //
                HttpStatus.FORBIDDEN.value(), 
                "Access denied", 
                e.getMessage(), 
                request.getRequestURI());
        // retorna o objeto StandarError com o código HTTP 200
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(err);
    }

    @ExceptionHandler(FileException.class) // indica que é um método que trata a exceção FileException
    public ResponseEntity<StandarError> fileException(FileException e, HttpServletRequest request) { // recebe a exceção como parâmetro
        // cria o objeto StandarError
        StandarError err = new StandarError(System.currentTimeMillis(), //
                HttpStatus.BAD_REQUEST.value(), 
                "File error", 
                e.getMessage(), 
                request.getRequestURI());
        
        // retorna o objeto StandarError com o código HTTP 200
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }

     @ExceptionHandler(AmazonServiceException.class) // indica que é um método que trata a exceção AmazonS3Exception
    public ResponseEntity<StandarError> amazonServiceException(AmazonServiceException e, HttpServletRequest request) { // recebe a exceção como parâmetro
        HttpStatus code = HttpStatus.valueOf(e.getErrorCode());

        StandarError err = new StandarError(System.currentTimeMillis(), //
                code.value(), 
                "Error Amazon Service", 
                e.getMessage(), 
                request.getRequestURI());
        // retorna o objeto StandarError com o código HTTP 200
        return ResponseEntity.status(code).body(err);
    }

     @ExceptionHandler(AmazonClientException.class) // indica que é um método que trata a exceção AmazonS3Exception
    public ResponseEntity<StandarError> amazonClientException(AmazonClientException e, HttpServletRequest request) { // recebe a exceção como parâmetro
        // cria o objeto StandarError
        StandarError err = new StandarError(System.currentTimeMillis(),
                HttpStatus.BAD_REQUEST.value(), 
                "Error amazon Client", 
                e.getMessage(), 
                request.getRequestURI());
        
        // retorna o objeto StandarError com o código HTTP 200
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }

    @ExceptionHandler(AmazonS3Exception.class) // indica que é um método que trata a exceção AmazonS3Exception
    public ResponseEntity<StandarError> amazonS3Exception(AmazonS3Exception e, HttpServletRequest request) { // recebe a exceção como parâmetro
        // cria o objeto StandarError
        StandarError err = new StandarError(System.currentTimeMillis(),
                HttpStatus.BAD_REQUEST.value(), 
                "Error AmazonS3", 
                e.getMessage(), 
                request.getRequestURI());
        
        // retorna o objeto StandarError com o código HTTP 200
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }


}
