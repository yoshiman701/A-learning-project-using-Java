package com.example.demo.request;

public class LoginRequest {
    private String name;
    private String password;

    public LoginRequest(String name, String password) {
        this.name = name;
        this.password = password;
    }
    @Override
    public String toString() {
        return "User{password=" + password + ", name='" + name + "'}";
    }
    // ゲッターとセッター
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
