package com.example.demo.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class UserRegistrationRequest {
    @NotBlank(message = "名前は必須です")
    private String name;

    //@JsonProperty("password")
    @Size(min = 6, message = "パスワードは6文字以上にしてください")
    private String password;

    // getterとsetterを用意  
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

