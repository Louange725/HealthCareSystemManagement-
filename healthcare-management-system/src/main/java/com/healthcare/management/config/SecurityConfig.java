package com.healthcare.management.config;
import com.healthcare.management.security.*;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
 private final JwtAuthenticationFilter jwtFilter;
 private final CustomUserDetailsService userDetails;
 public SecurityConfig(JwtAuthenticationFilter jwtFilter,CustomUserDetailsService userDetails){this.jwtFilter=jwtFilter;this.userDetails=userDetails;}
 @Bean
 SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
  return http.csrf(csrf->csrf.disable())
   .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   .authorizeHttpRequests(a->a.requestMatchers("/api/auth/**","/swagger-ui/**","/swagger-ui.html","/v3/api-docs/**","/oauth2/**","/login/oauth2/**").permitAll()
    .requestMatchers(HttpMethod.GET,"/api/departments/**","/api/doctors/**").permitAll()
    .anyRequest().authenticated())
   .authenticationProvider(authenticationProvider())
   .addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class).build();
 }
 @Bean
 DaoAuthenticationProvider authenticationProvider(){
  DaoAuthenticationProvider p=new DaoAuthenticationProvider(); p.setUserDetailsService(userDetails); p.setPasswordEncoder(passwordEncoder()); return p;
 }
 @Bean AuthenticationManager authenticationManager(AuthenticationConfiguration c) throws Exception{return c.getAuthenticationManager();}
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
}
