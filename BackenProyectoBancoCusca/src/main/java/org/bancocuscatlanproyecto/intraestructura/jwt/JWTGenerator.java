package org.bancocuscatlanproyecto.intraestructura.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static org.bancocuscatlanproyecto.intraestructura.jwt.Constants.*;

@Service
public class JWTGenerator {

    public String getToken(String username) {

        List<GrantedAuthority> authoritiesList = AuthorityUtils.commaSeparatedStringToAuthorityList(
                SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().findFirst().toString()
        );

        String token = Jwts.builder().setId("bancocusca")
                .setSubject(username)
                .claim("authorities",authoritiesList.stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList()))
                .setIssuedAt(new Date(System.currentTimeMillis() + 3600000))
                .setExpiration(new Date(System.currentTimeMillis()+ TOKEN_EXPIRES_IN))// A la hora de creacion se le sumara 20mn de duracion
                .signWith(getSignedSecretKey(SUPER_SECRET_KEY), SignatureAlgorithm.HS512) //firmando el token
                .compact();

        return "Bearer "+token;

    }
}
