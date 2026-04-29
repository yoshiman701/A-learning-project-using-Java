package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Table(name = "users")
public class User {
    @Id
    // IDの自動生成戦略を指定しています。データベースにより最適な方法でIDが生成されます。
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotBlank(message = "名前は必須です")
    private String name;
    @Size(min = 6, message = "パスワードは6文字以上にしてください")
    private String password;
    @Column(name = "auth", nullable = false, columnDefinition = "int default 0")
    private int auth = 0;
    @Override
    public String toString() {
        return "User{id=" + id + "password=" + password + "auth=" + auth +  ", name='" + name + "'}";
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public int getAuth() {
        return auth;
    }

    public void setAuth(int auth) {
        this.auth = auth;
    }
    
}