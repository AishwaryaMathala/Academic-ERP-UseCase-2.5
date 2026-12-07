
package com.academic.erp.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
public class SecurityConfig {

 @Value("${app.frontend-url}")
 private String frontend;

 @Value("${app.admin-emails}")
 private String admins;

 @Bean
 SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

  http
          .csrf(c -> c.disable())
          .cors(Customizer.withDefaults())

          .authorizeHttpRequests(a -> a
                  .requestMatchers(
                          "/api/auth/demo",
                          "/api/auth/me",
                          "/error"
                  ).permitAll()

                  .requestMatchers(
                          HttpMethod.GET,
                          "/api/domains",
                          "/api/timetable/**",
                          "/api/courses/*/students"
                  ).hasAnyRole("ADMIN", "USER")

                  .requestMatchers("/api/admin/**")
                  .hasRole("ADMIN")

                  .anyRequest().authenticated()
          )

          .oauth2Login(o -> o
                  .userInfoEndpoint(u -> u
                          .oidcUserService(oidcUserRequest -> {

                           var oidcUser = new OidcUserService()
                                   .loadUser(oidcUserRequest);

                           String email = oidcUser.getAttribute("email");

                           boolean isAdmin = Arrays.stream(admins.split(","))
                                   .map(String::trim)
                                   .anyMatch(x ->
                                           x.equalsIgnoreCase(email)
                                   );

                           String role = isAdmin ? "ADMIN" : "USER";

                           return new DefaultOidcUser(
                                   List.of(
                                           new SimpleGrantedAuthority("ROLE_" + role)
                                   ),
                                   oidcUser.getIdToken(),
                                   oidcUser.getUserInfo(),
                                   "sub"
                           );
                          })
                  )
                  .defaultSuccessUrl(frontend + "/?login=success", true)
          )

          .logout(l -> l
                  .logoutUrl("/api/auth/logout")
                  .logoutSuccessHandler(
                          (req, res, auth) -> res.setStatus(204)
                  )
                  .invalidateHttpSession(true)
                  .deleteCookies("JSESSIONID")
          );

  return http.build();
 }

 @Bean
 CorsConfigurationSource corsConfigurationSource() {

  CorsConfiguration c = new CorsConfiguration();

  c.setAllowedOrigins(List.of(frontend));
  c.setAllowedMethods(
          List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
  );
  c.setAllowedHeaders(List.of("*"));
  c.setAllowCredentials(true);

  UrlBasedCorsConfigurationSource s =
          new UrlBasedCorsConfigurationSource();

  s.registerCorsConfiguration("/**", c);

  return s;
 }
}
