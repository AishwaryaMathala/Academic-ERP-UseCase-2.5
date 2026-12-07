
package com.academic.erp.controller;

import com.academic.erp.dto.UserDto;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

 @Value("${app.admin-emails}")
 private String admins;

 @Value("${app.demo-mode:true}")
 private boolean demo;

 @GetMapping("/me")
 public ResponseEntity<UserDto> me(
         Authentication authentication,
         HttpSession session) {

  if (authentication == null || !authentication.isAuthenticated()) {
   return ResponseEntity.status(401).build();
  }

  if (authentication.getPrincipal() instanceof OAuth2User user) {
   return ResponseEntity.ok(
           user(user.getAttribute("name"), user.getAttribute("email"))
   );
  }

  Object demoUser = session.getAttribute("demoUser");

  if (demoUser instanceof UserDto u) {
   return ResponseEntity.ok(u);
  }

  return ResponseEntity.status(401).build();
 }

 @PostMapping("/demo")
 public ResponseEntity<UserDto> demo(
         @RequestParam String role,
         HttpSession session) {

  if (!demo) {
   return ResponseEntity.status(404).build();
  }

  String normalized = role.toUpperCase(Locale.ROOT);

  if (!List.of("ADMIN", "USER").contains(normalized)) {
   return ResponseEntity.badRequest().build();
  }

  UserDto u = normalized.equals("ADMIN")
          ? new UserDto("Demo Admin",
          "admin.academicerp.demo@gmail.com", "ADMIN")
          : new UserDto("Demo Student",
          "student.academicerp.demo@gmail.com", "USER");

  var authority = new SimpleGrantedAuthority("ROLE_" + normalized);

  Authentication authentication =
          new UsernamePasswordAuthenticationToken(
                  u.email(),
                  null,
                  List.of(authority)
          );

  SecurityContext context = SecurityContextHolder.createEmptyContext();
  context.setAuthentication(authentication);
  SecurityContextHolder.setContext(context);

  session.setAttribute("demoUser", u);

  session.setAttribute(
          HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
          context
  );

  return ResponseEntity.ok(u);
 }

 private UserDto user(String name, String email) {
  String role = Arrays.stream(admins.split(","))
          .map(String::trim)
          .anyMatch(x -> x.equalsIgnoreCase(email))
          ? "ADMIN" : "USER";

  return new UserDto(name, email, role);
 }
}
