package com.example.demo.controller;


import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.demo.model.User;
import com.example.demo.request.LoginRequest;
import com.example.demo.service.AuthService;
import com.example.demo.utils.JwtTokenProvider;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.Cookie;


@RestController
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    public AuthController(AuthService authService, AuthenticationManager authenticationManager, JwtTokenProvider jwtTokenProvider) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @PostMapping("/UserLogin")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        //return ResponseEntity.ok().body("ログインしました");

        try {
            System.err.println("------UserLoginStart-------");
            System.err.println(loginRequest.getName());
            System.err.println(loginRequest.getPassword());
            // ログインに成功したかどうか
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getName(),
                    loginRequest.getPassword()
                )
            );
            //
            // ログインに成功したときに返されるuserオブジェクトからデータを取り出す 
            SecurityContextHolder.getContext().setAuthentication(authentication);
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            Object principal = auth.getPrincipal();

            if (principal instanceof UserDetails) {
                UserDetails userDetails = (UserDetails) principal;
                String username = userDetails.getUsername();
                String password = userDetails.getPassword();
                Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
                authorities.stream().map(GrantedAuthority::getAuthority).forEach(role -> {System.err.println(role);});
            }
            //
            // 取り出したデータからトークンを生成
            User userData = authService.findByUserData(authentication.getName());
            Long userId = userData.getId();
            int auther = userData.getAuth();
            // 必要に応じてJWTトークンを生成
            String token = this.jwtTokenProvider.createToken(userId, auther); 
            // Cookieを作成
            Cookie jwtCookie = new Cookie("jwttoken", token);
            System.err.println("6");
            // セキュリティ設定（必要に応じて）
            jwtCookie.setHttpOnly(true); // JavaScriptからアクセス不可
            jwtCookie.setSecure(true);   // HTTPS通信のみ
            jwtCookie.setPath("/");      // 有効範囲
            jwtCookie.setMaxAge(60 * 60 * 24); // 1日有効
            
            return ResponseEntity.ok()
            .header("Set-Cookie", createCookieHeader(jwtCookie))
            .body("ログインしました");
        
        } catch (BadCredentialsException e) {
            // 認証情報が間違っている場合
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("認証情報が正しくありません");
        } catch (LockedException e) {
            // アカウントがロックされている場合
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("アカウントがロックされています");
        } catch (DisabledException e) {
            // アカウントが無効化されている場合
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("アカウントが無効かされています");
        }
    }
    @PostMapping("/test")
    public ResponseEntity<?> test(@RequestBody LoginRequest loginRequest) {
        //return ResponseEntity.ok().body("ログインしました");

        try {
            System.err.println("------UserLoginStart-------");
            System.err.println(loginRequest.getName());
            System.err.println(loginRequest.getPassword());
            // ログインに成功したかどうか
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getName(),
                    loginRequest.getPassword()
                )
            );
            //
            // ログインに成功したときに返されるuserオブジェクトからデータを取り出す 
            SecurityContextHolder.getContext().setAuthentication(authentication);
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            Object principal = auth.getPrincipal();

            if (principal instanceof UserDetails) {
                UserDetails userDetails = (UserDetails) principal;
                String username = userDetails.getUsername();
                String password = userDetails.getPassword();
                Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
                // for (GrantedAuthority authority : authorities) {
                //     System.out.println("-------------");
                //     System.out.println(authority);
                //     System.out.println("-------------");
                // }
                
                System.err.println("------AuthCont-------");
                authorities.stream().map(GrantedAuthority::getAuthority).forEach(role -> {System.err.println(role);});
                System.err.println(username);
                System.err.println(password);
                System.err.println(authorities);
                System.err.println("------AuthCont-------");
                // ここで必要な情報を取得できます
            }
            //
            // 取り出したデータからトークンを生成
            User userData = authService.findByUserData(authentication.getName());
            Long userId = userData.getId();
            int auther = userData.getAuth();
            // 必要に応じてJWTトークンを生成
            String token = this.jwtTokenProvider.createToken(userId, auther); 
            // Cookieを作成
            Cookie jwtCookie = new Cookie("jwttoken", token);
            System.err.println("6");
            // セキュリティ設定（必要に応じて）
            jwtCookie.setHttpOnly(true); // JavaScriptからアクセス不可
            jwtCookie.setSecure(true);   // HTTPS通信のみ
            jwtCookie.setPath("/");      // 有効範囲
            jwtCookie.setMaxAge(60 * 60 * 24); // 1日有効
            
            return ResponseEntity.ok()
            .header("Set-Cookie", createCookieHeader(jwtCookie))
            .body(token);
        
        } catch (BadCredentialsException e) {
            // 認証情報が間違っている場合
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("認証情報が正しくありません");
        } catch (LockedException e) {
            // アカウントがロックされている場合
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("アカウントがロックされています");
        } catch (DisabledException e) {
            // アカウントが無効化されている場合
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("アカウントが無効かされています");
        }
    }
    @PostMapping("/UserLogout")
    public ResponseEntity<?> logout() {
        // 空のクッキーを設定し、即座に削除
        Cookie deleteCookie = new Cookie("jwttoken", null);
        deleteCookie.setHttpOnly(true);
        deleteCookie.setSecure(false); // 必要に応じてHTTPSに合わせて設定
        deleteCookie.setPath("/");
        deleteCookie.setMaxAge(0); // これによりクッキーが削除される

        return ResponseEntity.ok()
            .header("Set-Cookie", createCookieHeader(deleteCookie))
            .body("ログアウトしました");
    }
    // Cookieをヘッダー用の文字列に変換するヘルパーメソッド
    private String createCookieHeader(Cookie cookie) {
        StringBuilder sb = new StringBuilder();

        // Cookie名と値を設定
        sb.append(cookie.getName()).append("=").append(cookie.getValue());

        // Max-Age属性を設定（正の値のみ）
        if (cookie.getMaxAge() > 0) {
            sb.append("; Max-Age=").append(cookie.getMaxAge());
        }

        // Secure属性を設定
        if (cookie.getSecure()) {
            sb.append("; Secure");
            // Secureがtrueの場合、SameSite=Noneを設定
            sb.append("; SameSite=None");
        } else {
            // Secureがfalseの場合、SameSite=LaxやStrictも選択肢
            // 必要に応じて設定してください
            sb.append("; SameSite=Lax");
        }

        // HttpOnly属性を設定
        if (cookie.isHttpOnly()) {
            sb.append("; HttpOnly");
        }

        return sb.toString();
    }
}

