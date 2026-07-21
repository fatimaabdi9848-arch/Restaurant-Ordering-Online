package com.restaurant.Security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import com.restaurant.User.User;

import javax.crypto.SecretKey;
import java.util.Date;


@Service
public class JwtService {


    private final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(
                    "restaurantSecretKeyRestaurantSecretKeyrestaurantSecretKey"
                            .getBytes()
            );



    public String generateToken(User user){


        return Jwts.builder()

                .subject(user.getEmail())

                .claim(
                        "role",
                        user.getRole()
                )

                .issuedAt(new Date())

                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 60 * 24
                        )
                )

                .signWith(SECRET_KEY)

                .compact();

    }




    public String extractEmail(String token){


        return Jwts.parser()

                .verifyWith(SECRET_KEY)

                .build()

                .parseSignedClaims(token)

                .getPayload()

                .getSubject();

    }

}