package com.healthcare.management.service;
import com.healthcare.management.dto.*;
import com.healthcare.management.entity.User;
import com.healthcare.management.enums.Role;
import com.healthcare.management.repository.UserRepository;
import com.healthcare.management.security.JwtService;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder; private final AuthenticationManager authManager; private final JwtService jwt;
 public AuthService(UserRepository users,PasswordEncoder encoder,AuthenticationManager authManager,JwtService jwt){this.users=users;this.encoder=encoder;this.authManager=authManager;this.jwt=jwt;}
 public AuthResponse register(RegisterRequest req){
  if(users.existsByEmail(req.email())) throw new IllegalArgumentException("Email is already registered");
  User u=new User(); u.setFullName(req.fullName()); u.setEmail(req.email().toLowerCase()); u.setPassword(encoder.encode(req.password())); u.setRole(Role.PATIENT);
  u=users.save(u); return response(u);
 }
 public AuthResponse login(LoginRequest req){
  authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email().toLowerCase(),req.password()));
  User u=users.findByEmail(req.email().toLowerCase()).orElseThrow(); return response(u);
 }
 private AuthResponse response(User u){return new AuthResponse(jwt.generate(u.getEmail(),u.getRole().name()),"Bearer",u.getId(),u.getFullName(),u.getEmail(),u.getRole().name());}
}
