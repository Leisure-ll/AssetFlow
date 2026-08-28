package com.assetflow.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration @EnableWebSecurity
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean org.springframework.security.authentication.AuthenticationManager authenticationManager(org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration configuration) throws Exception { return configuration.getAuthenticationManager(); }
 @Bean UserDetailsService users(PasswordEncoder encoder){
  return new InMemoryUserDetailsManager(
   User.withUsername("admin").password(encoder.encode("admin123")).authorities(new SimpleGrantedAuthority("ROLE_ADMIN")).build(),
   User.withUsername("operator").password(encoder.encode("operator123")).authorities(new SimpleGrantedAuthority("ROLE_OPERATOR")).build());
 }
 @Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
  http.csrf().disable().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and().authorizeRequests()
   .antMatchers("/api/auth/**", "/actuator/health").permitAll().anyRequest().authenticated();
  http.addFilterBefore(new TokenFilter(), UsernamePasswordAuthenticationFilter.class); return http.build();
 }
}


