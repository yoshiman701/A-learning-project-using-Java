package com.example.demo.utils;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;

@Component
public class AuthorizationService {

    private final JwtTokenProvider jwtTokenProvider;

    public AuthorizationService(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    /**
     * トークンの検証と権限の確認を行う
     * @param token JWTトークン
     * @param requiredAuth 必要な権限レベル
     * @return trueなら権限あり、falseなら権限なし
     */
    public boolean hasAuthority(String token, int requiredAuth) {
        if (token == null || !jwtTokenProvider.validateToken(token)) {
            return false;
        }
        Claims claims = jwtTokenProvider.getUserAuthId(token);
        Integer auth = claims.get("auth", Integer.class);
        return auth != null && auth >= requiredAuth;
    }
}
