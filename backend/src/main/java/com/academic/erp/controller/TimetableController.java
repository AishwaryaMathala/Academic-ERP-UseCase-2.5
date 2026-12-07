package com.academic.erp.controller;
import com.academic.erp.dto.*; import com.academic.erp.repository.TimetableRepository; import jakarta.servlet.http.HttpSession; import org.springframework.beans.factory.annotation.Value; import org.springframework.http.*; import org.springframework.security.oauth2.core.user.OAuth2User; import org.springframework.security.core.annotation.AuthenticationPrincipal; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api") public class TimetableController {
 private final TimetableRepository repo; @Value("${app.admin-emails}") private String admins;
 public TimetableController(TimetableRepository repo){this.repo=repo;}
 @GetMapping("/domains") public List<DomainDto> domains(){return repo.domains();}
 @GetMapping("/timetable/{domainId}") public ResponseEntity<?> timetable(@PathVariable long domainId){if(domainId<=0||!repo.domainExists(domainId))return ResponseEntity.status(404).body(Map.of("message","Domain not found"));return ResponseEntity.ok(repo.timetable(domainId));}
 @GetMapping("/courses/{courseId}/students") public ResponseEntity<?> students(@PathVariable long courseId){if(courseId<=0||!repo.courseExists(courseId))return ResponseEntity.status(404).body(Map.of("message","Course not found"));return ResponseEntity.ok(repo.students(courseId));}
 @GetMapping("/admin/ping") public ResponseEntity<?> adminPing(@AuthenticationPrincipal OAuth2User user,HttpSession session){Object d=session.getAttribute("demoUser");boolean isAdmin=d instanceof UserDto u&&u.role().equals("ADMIN");if(user!=null){String email=user.getAttribute("email");isAdmin=Arrays.stream(admins.split(",")).map(String::trim).anyMatch(x->x.equalsIgnoreCase(email));}return isAdmin?ResponseEntity.ok(Map.of("message","Admin access verified")):ResponseEntity.status(403).body(Map.of("message","Admin role required"));}
}
