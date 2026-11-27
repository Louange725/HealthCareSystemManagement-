package com.healthcare.management.controller;
import com.healthcare.management.dto.*;
import com.healthcare.management.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 private final AuthService auth;
 public AuthController(AuthService auth){this.auth=auth;}

 @PostMapping("/register")
 public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest req){return ResponseEntity.status(HttpStatus.CREATED).body(auth.register(req));}

 @PostMapping("/login")
 public AuthResponse login(@Valid @RequestBody LoginRequest req){return auth.login(req);}

 @GetMapping("/oauth2-success")
 public String oauthSuccess(){return "Google OAuth2 login succeeded. Configure a success handler to issue an application JWT before using API bearer authentication.";}
}
