package org.bancocuscatlanproyecto.intraestructura.jwt;

import io.jsonwebtoken.security.Keys;
import org.apache.tomcat.util.codec.binary.Base64;

import java.nio.charset.StandardCharsets;
import java.security.Key;

public class Constants {
    public static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String TOKEN_BEARER_PREFIX= "Bearer";

    public static final String SUPER_SECRET_KEY = "9fK3sL8dQvB1xYzR2pT6mW4aV7nC0bJ5eH8qS1uF3gL6kD2rZ0yN9tX7wP4vM8aB1";
    public static  final Long TOKEN_EXPIRES_IN = 2000000L; //20 minutos de duracion del jwt

    public static Key getSignedSecretKey(String secretKey) {    // generamos el hash para nuestra clave secreta
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }


}
