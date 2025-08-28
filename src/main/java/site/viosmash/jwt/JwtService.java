package site.viosmash.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Header;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.Resource;
import jakarta.persistence.Table;
import org.springframework.stereotype.Service;
import site.viosmash.constants.JwtClaims;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

    @Resource
    private JwtProperties jwtProperties;

    public String generateToken(Map<String, Object> claims) {
        String token = Jwts.builder()
                .addClaims(claims)
                .signWith(getSigningKey())
                .compact();
        return token;
    }

    public Boolean isExpired(String token) {
        Long expiredAt = (Long) extractClaim(JwtClaims.EXPIRED, token);
        return System.currentTimeMillis() > expiredAt;
    }


    public Object extractClaim(String claim, String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(getSigningKey())
                .build()
                .parseClaimsJwt(token)
                .getBody();
        return claims.get(claim);
    }


    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.getSecretKey());
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
