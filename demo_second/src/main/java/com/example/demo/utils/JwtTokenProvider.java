package com.example.demo.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider {
    @Value("${jwt.secret}")
    private String secretKey;
    // HMAC-SHAアルゴリズム（例：HS256, HS384, HS512）を使用する場合、RFC 7518の規定により、キーの長さは少なくとも256ビット（32バイト）である必要があります。
    private final long validityInMilliseconds = 30000; // 30秒
    // secretKeyという文字列からHMAC署名に使用する秘密鍵（Keyオブジェクト）を生成
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }
    // トークン生成
    public String createToken(Long userId, int auth) {
        // ペイロード部分に含める情報
        Claims claims = Jwts.claims();
        claims.put("userId", userId);
        claims.put("auth", auth);
        Date now = new Date();
        // 有効期限
        Date validity = new Date(now.getTime() + validityInMilliseconds);

        return Jwts.builder()
                .setClaims(claims)
                // トークン発行日時
                .setIssuedAt(now)
                // 有効期限
                .setExpiration(validity)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // トークン検証とユーザー情報取得
    public Claims getUserAuthId(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims;
    }

    public boolean validateToken(String token) {
        try {
            JwtParser parser = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build();
            parser.parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            // 例外処理（トークン無効や期限切れなど）
            return false;
        }
    }
}
