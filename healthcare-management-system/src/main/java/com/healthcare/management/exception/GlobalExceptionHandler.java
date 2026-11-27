package com.healthcare.management.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class)

 public ResponseEntity<?> badRequest(RuntimeException e){

  return ResponseEntity.badRequest().body(Map.of("error",e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class)

 public ResponseEntity<?> validation(MethodArgumentNotValidException e){
  return ResponseEntity.badRequest().body(Map.of("error","Validation failed","details",e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).toList()));}
 @ExceptionHandler(java.util.NoSuchElementException.class)

 public ResponseEntity<?> notFound(RuntimeException e){
  return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","Resource not found"));}
}
