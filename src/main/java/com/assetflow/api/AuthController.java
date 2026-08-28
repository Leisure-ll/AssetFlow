package com.assetflow.api;

import com.assetflow.security.TokenFilter;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 private final AuthenticationManager manager;
 public AuthController(AuthenticationManager manager){this.manager=manager;}
 @PostMapping("/login") public Map<String,String> login(@RequestBody LoginRequest req){
  Authentication auth=manager.authenticate(new UsernamePasswordAuthenticationToken(req.username,req.password));
  UserDetails user=(UserDetails)auth.getPrincipal();
  String header=encode("HS256");
  String role=user.getAuthorities().iterator().next().getAuthority().substring(5);
  String payload=encode(user.getUsername()+"|"+role+"|"+(System.currentTimeMillis()/1000+7200));
  return Collections.singletonMap("token",header+"."+payload+"."+TokenFilter.sign(header+"."+payload));
 }
 public static class LoginRequest { public String username; public String password; }
 private static String encode(String value){return Base64.getUrlEncoder().withoutPadding().encodeToString(value.getBytes(StandardCharsets.UTF_8));}
}
