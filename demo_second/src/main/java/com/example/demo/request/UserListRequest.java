package com.example.demo.request;
import java.util.List;

public class UserListRequest {
    private List<UserRegistrationRequest> userList; // リストを追加

    public List<UserRegistrationRequest> getUserList() { return userList; }
    public void setUserList(List<UserRegistrationRequest> userList) { this.userList = userList; }
}
