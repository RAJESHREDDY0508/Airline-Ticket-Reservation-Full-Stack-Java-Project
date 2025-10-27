package com.example.airline.controller;
import com.example.airline.security.JwtService; import org.springframework.http.ResponseEntity; import org.springframework.security.authentication.*; import org.springframework.security.core.AuthenticationException; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/auth")
public class AuthController {
  private final AuthenticationManager am; private final JwtService jwt;
  public AuthController(AuthenticationManager am, JwtService jwt){ this.am=am; this.jwt=jwt; }
  public record LoginRequest(String username,String password){}
  @PostMapping("/login") public ResponseEntity<?> login(@RequestBody LoginRequest r){
    try{ am.authenticate(new UsernamePasswordAuthenticationToken(r.username(), r.password())); return ResponseEntity.ok(Map.of("token", jwt.generate(r.username()), "tokenType","Bearer")); }
    catch(AuthenticationException e){ return ResponseEntity.status(401).body(Map.of("error","Invalid credentials")); }
  }
}