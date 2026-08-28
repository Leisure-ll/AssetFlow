package com.assetflow.security;
import javax.servlet.*; import javax.servlet.http.*; import java.io.IOException; import java.nio.charset.StandardCharsets; import java.util.Base64;
import org.springframework.web.filter.OncePerRequestFilter;
import javax.crypto.Mac; import javax.crypto.spec.SecretKeySpec;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken; import org.springframework.security.core.authority.SimpleGrantedAuthority; import org.springframework.security.core.context.SecurityContextHolder;
public class TokenFilter extends OncePerRequestFilter {
 public static final String SECRET="assetflow-demo-secret-change-me";
 protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws IOException,ServletException{String h=req.getHeader("Authorization"); if(h!=null&&h.startsWith("Bearer ")){String token=h.substring(7); String[] p=token.split("\\."); if(p.length==3&&sign(p[0]+"."+p[1]).equals(p[2])){String[] body=new String(Base64.getUrlDecoder().decode(p[1]),StandardCharsets.UTF_8).split("\\|",2); SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(body[0],null,java.util.Collections.singletonList(new SimpleGrantedAuthority("ROLE_"+body[1]))));}} chain.doFilter(req,res);}
 public static String sign(String input){try{Mac mac=Mac.getInstance("HmacSHA256");mac.init(new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8),"HmacSHA256"));return Base64.getUrlEncoder().withoutPadding().encodeToString(mac.doFinal(input.getBytes(StandardCharsets.UTF_8)));}catch(Exception e){throw new IllegalStateException(e);}}
}


