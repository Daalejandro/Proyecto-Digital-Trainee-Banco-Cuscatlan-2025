package org.bancocuscatlanproyecto.intraestructura.jwt;

import io.jsonwebtoken.*;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.bancocuscatlanproyecto.aplication.CustomDetailsService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import static org.bancocuscatlanproyecto.intraestructura.jwt.JWTValidate.*;

@Component
public class JWTAuthorizationFilter  extends OncePerRequestFilter {

    private CustomDetailsService customDetailsService;

    public JWTAuthorizationFilter(CustomDetailsService customDetailsService) {
        this.customDetailsService = customDetailsService;
    }

    // Para auth que el token este correcto
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // PERMITIR que el login pase sin token
        if (request.getServletPath().equals("/api/v1/security/login")) {
            filterChain.doFilter(request, response);
            return;
        }

       try {
           // validar que el token venga como propiedad
           if (tokenExist(request, response)) {
               Claims claims = JWTValid(request);
               if (claims.get("authorities") != null) {
                   setAuthentication(claims, customDetailsService);
               } else {
                   SecurityContextHolder.clearContext();
               }
           } else {
               SecurityContextHolder.clearContext();
           }
           filterChain.doFilter(request, response);
       }catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException e) {
           response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
           response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
           return;
       }
    }
}
