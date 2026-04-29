package com.example.demo.config;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.demo.service.AuthService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private final AuthService authService;
    @Autowired
    public SecurityConfig(AuthService authService) {
        this.authService = authService;
    }

    @Bean
    // AuthenticationManagerをカスタマイズ
    // 引数はSpring Securityの設定クラスで、HTTPリクエストに対するセキュリティ設定を行うためのクラス
    // このメソッドが例外をスローする可能性があることを示しています。
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        System.err.println("authenticationManager-1");
        try {
            // 必要な操作
        return http.getSharedObject(AuthenticationManagerBuilder.class)
            // authenticationProviderで独自の認証処理daoAuthenticationProvider()を登録 
            .authenticationProvider(daoAuthenticationProvider())
            // 必要な操作
            .build();
        } finally {
            //
        }
        // catch(AuthenticationException e) {
        //     System.err.println(e);
        //     throw e;
        // }
        
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        // 認証処理を担当する認証プロバイダーの一つにユーザーデータの取得方法を指定している
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            System.err.println("UserDetailsService-1");
            System.err.println(username);
            if (someCondition()) {
                // データソース1からユーザ情報を取得
                return loadUserFromDataSource1(username);
            } else {
                // データソース2からユーザ情報を取得
                return loadUserFromDataSource2(username);
            }
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // データソース1からユーザ情報を取得するメソッド例
    private UserDetails loadUserFromDataSource1(String username) {
        
        // authServiceからユーザーデータを取得
        com.example.demo.model.User userEntity = authService.findByUserData(username);
        if (userEntity == null) {
            throw new UsernameNotFoundException("ユーザーが見つかりません: " + username);
        }
        System.err.println("------------------");
        System.err.println(userEntity.getName());
        System.err.println(userEntity.getPassword());
        System.err.println(userEntity.getAuth());
        String ty = String.valueOf(1);
        System.err.println("------------------");
        List<GrantedAuthority> authorities = new ArrayList<>();
        
        authorities.add(new SimpleGrantedAuthority(ty));

        // UserDetailsを作成して返す
        // public User(String username, String password, Collection<? extends GrantedAuthority> authorities)
        return new User(userEntity.getName(), userEntity.getPassword(), authorities);
    }

    // データソース2からユーザ情報を取得するメソッド例
    private UserDetails loadUserFromDataSource2(String username) {
        // 例：別のリポジトリやAPIを呼び出す
        throw new UnsupportedOperationException("実装を追加してください");
    }

    // アプリケーションのセキュリティルール
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
        // すべてのリクエストに対してアクセスを許可する設定
            .authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll())
            // CSRF保護を無効
            // .csrf(csrf -> csrf
            //     .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
            //     //.csrfTokenRepository(cookieCsrfTokenRepository())
            //     )
            .csrf(csrf -> csrf.disable())
            // CSRFトークンをHttpOnlyクッキーに保存
                
            // 標準のフォームベースのログイン機能,Spring Securityのデフォルトのログインフォームは使用されません。
            .formLogin(form -> form.disable())
            // HTTP Basic認証も無効にしています。これにより、ブラウザの認証ダイアログや基本認証を用いたアクセスも許可されません。
            .httpBasic(httpBasic -> httpBasic.disable());

       
        return http.build();
    }
    private boolean someCondition() {
        // 条件判定ロジック（例：リクエストパラメータや環境変数に基づく）
        return true; // 例として常にtrue
    }
}
