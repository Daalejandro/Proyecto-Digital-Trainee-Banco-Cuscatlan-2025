package org.bancocuscatlanproyecto.intraestructura.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.bancocuscatlanproyecto.aplication.CustomDetailsService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import javax.crypto.SecretKey;

import static org.bancocuscatlanproyecto.intraestructura.jwt.Constants.*;


public class JWTValidate {

    // valida que el token venga en la peticion
    public static boolean tokenExist(HttpServletRequest request, HttpServletResponse response) {

        String header = request.getHeader(HEADER_AUTHORIZATION);
        if (header == null || !header.startsWith(TOKEN_BEARER_PREFIX)) {
            return false;
        }
        return true;
    }

    //valida que el token sea el correcto
    public static Claims JWTValid(HttpServletRequest request) {
        String token = request.getHeader(HEADER_AUTHORIZATION).replace(TOKEN_BEARER_PREFIX, "");

        return Jwts.parserBuilder()
                .setSigningKey(getSignedSecretKey(SUPER_SECRET_KEY))
                .build()
                .parseClaimsJws(token)
                .getBody();



    }

    // Autenticar al usuario en el flujo de sp
    public static void setAuthentication(Claims claims, CustomDetailsService customDetailsService) {

        // Obtenemos el usuario desde la DB
        UserDetails userDetails = customDetailsService.loadUserByUsername(claims.getSubject());
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);

    }
}


