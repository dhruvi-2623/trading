package com.dhruvi.Trading.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.crypto.SecretKey;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtTokenValidator extends OncePerRequestFilter {

  @Override
  protected void doFilterInternal(
      HttpServletRequest request,
      HttpServletResponse response,
      FilterChain filterChain
  ) throws ServletException, IOException {

    String header = request.getHeader(JwtConstant.JWT_HEADER);

    if (header == null || !header.startsWith("Bearer ")) {
      filterChain.doFilter(request, response);
      return;
    }

    String token = header.substring(7);

    try {
      SecretKey key = Keys.hmacShaKeyFor(JwtConstant.SECRET_KEY.getBytes(StandardCharsets.UTF_8));

      Claims claims = Jwts.parser()
          .verifyWith(key)
          .build()
          .parseSignedClaims(token)
          .getPayload();

          System.out.println("Claims: " + claims); //EXAMPLEEEEE


      String email = claims.get("email", String.class);    
      String authoritiesCsv = claims.get("authorities", String.class);

      List<GrantedAuthority> authorities =
          AuthorityUtils.commaSeparatedStringToAuthorityList(
              authoritiesCsv == null ? "" : authoritiesCsv
          );

      Authentication auth =
          new UsernamePasswordAuthenticationToken(email, null, authorities);

      SecurityContextHolder.getContext().setAuthentication(auth);

    } catch (JwtException | IllegalArgumentException e) {
      SecurityContextHolder.clearContext();
      response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      response.getWriter().write("Invalid or expired token");
      return;
    }

    filterChain.doFilter(request, response);
    System.out.println("JWT Filter running...");
System.out.println("Header: " + header);

  }

      public JwtTokenValidator() {
        System.out.println("✅ JwtTokenValidator bean created!");
    }

}
