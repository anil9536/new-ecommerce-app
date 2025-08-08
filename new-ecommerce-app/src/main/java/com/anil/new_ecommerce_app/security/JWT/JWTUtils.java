package com.anil.new_ecommerce_app.security.JWT;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
@Component
public class JWTUtils
{

    private final String SECRET_KEY = "ThisIsSecretKeyUsedForEncryptionDecryptionOfDatakdjddndhbbhbbjebjbjbjbfjebfjebfjebfjebfjebfjebfjbefjbefjbefjndchwdwcnddudnubv";

    // 5 mins // 1sec = 1000 ms -> 1 min = 60000 ms
    private final long TOKEN_EXPIRY_DURATION = 5 * 60000;

    Logger logger = LoggerFactory.getLogger(JWTUtils.class);
    //generating signin key
    private SecretKey getSecretKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    //getting Jwt from header
    public String getJwtFromHeader(HttpServletRequest httpServletRequest)
    {
        String bearerToken = httpServletRequest.getHeader("Authorization");
        logger.debug("Authorization Header : {}",bearerToken);
        if(bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
    //Genrating token from user name
    public String generateTokenFromUsername(UserDetails userDetails)
    {
        String userName = userDetails.getUsername();
        return Jwts.builder()
                .subject(userName)
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime() + TOKEN_EXPIRY_DURATION))
                .signWith(getSecretKey())
                .compact();
    }
    //Generating username from token
    public String getUsernameFromToken(String token)
    {
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
    //validate the token
    public boolean validateToken(String token)
    {
        try{
                System.out.println("validate");
                Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token);
            return true;
        } catch (MalformedJwtException e) {
            logger.error("Invalid JWT : {}",e.getMessage());
        }catch (ExpiredJwtException e) {
            logger.error("JWT token is expired : {}",e.getMessage());
        }catch(UnsupportedJwtException e){
            logger.error("JWT Token is Unsupported: {}",e.getMessage());
        }catch (IllegalArgumentException e){
            logger.error("Illegal Arguement  : {}",e.getMessage());
        }
        return false;
    }
}
