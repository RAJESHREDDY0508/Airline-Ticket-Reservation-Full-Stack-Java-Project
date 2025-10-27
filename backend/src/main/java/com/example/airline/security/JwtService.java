package com.example.airline.security;
import com.auth0.jwt.JWT; import com.auth0.jwt.algorithms.Algorithm; import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value; import org.springframework.security.core.userdetails.UserDetails; import org.springframework.stereotype.Service;
import java.util.Date;
@Service
public class JwtService {
  @Value("${app.jwt.secret:change-me}") private String secret;
  @Value("${app.jwt.expSeconds:36000}") private long expSeconds;
  public String generate(String username){ Algorithm alg=Algorithm.HMAC256(secret); return JWT.create().withSubject(username).withIssuedAt(new Date()).withExpiresAt(new Date(System.currentTimeMillis()+expSeconds*1000)).sign(alg); }
  public String getUsername(String token){ try{ DecodedJWT jwt=JWT.decode(token); return jwt.getSubject(); }catch(Exception e){ return null; } }
  public boolean validate(String token, UserDetails ud){ try{ Algorithm alg=Algorithm.HMAC256(secret); JWT.require(alg).withSubject(ud.getUsername()).build().verify(token); return true; }catch(Exception e){ return false; } }
}