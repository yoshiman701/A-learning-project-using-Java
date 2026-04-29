package com.example.demo.controller;

import com.example.demo.request.UserRegistrationRequest;
import com.example.demo.request.UserListRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import com.example.demo.utils.AuthorizationService;
import com.example.demo.utils.JwtTokenProvider;

import io.jsonwebtoken.Claims;
import jakarta.validation.Valid;

// REST APIのコントローラーです。メソッドから返される値は、そのままHTTPレスポンスのボディに自動的に書き込まれます。
@RestController
// このクラスの中のメソッドは、/usersというパスに対するリクエストを処理します。
@RequestMapping("/users") 
public class UserController {
private final UserService userService;
private final AuthorizationService authorizationService;

// オブジェクト同士の依存関係を、プログラムの外部から注入（セット）する仕組みです。依存関係の注入
// 例：UserControllerがUserServiceを使いたい場合、UserServiceのインスタンスをUserControllerに渡す方法です。
@Autowired
    public UserController(UserService userService, AuthorizationService authorizationService) {
        this.userService = userService;
        this.authorizationService = authorizationService;
    }

@Autowired
private JwtTokenProvider jwtTokenProvider;

@PostMapping("/postUserData")
    public ResponseEntity<String> createUser(@Valid @RequestBody User user, BindingResult result) {
        if (result.hasErrors()) {
            // バリデーションエラーの場合の処理  
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "バリデーションエラー");
        }
        Optional<User> userOptional = userService.getUsertByName(user.getName());
        System.err.println(user.getName());
        System.err.println(user.getPassword());
        if(!userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "ユーザー名が使用されています");
        }
        userService.saveUser(user);
        return ResponseEntity.ok("登録に成功しました"); // 200 OKを返す
    }
@PostMapping("/updateUserData")
    public ResponseEntity<String> updateUser(@Valid @RequestBody User user, BindingResult result) {
        if (result.hasErrors()) {
            // バリデーションエラーの場合の処理  
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "バリデーションエラー");
        }
        userService.getUsertById(user.getId())
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "ユーザーが存在しません"));
        Optional<User> sameUser = userService.getUsertByName(user.getName());
        if(sameUser.isPresent() && !sameUser.get().getId().equals(user.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "ユーザー名はすでに使用されています");
        }
        userService.updateUser(user);
        return ResponseEntity.ok("更新に成功しました"); // 200 OKを返す
    }
@PostMapping("/batchProcess")
    public String batchProcess(@RequestBody UserListRequest userList) {
        List<User> listUser = userService.getAllUsers();
        int size = listUser.size();
        if(size > 0) {
            return "データあり";
        }
        List<UserRegistrationRequest> postListUser = userList.getUserList();
        postListUser.forEach((user)-> {
            userService.saveBatchUser(user);
        });
        return "複数登録";
    }
@DeleteMapping("/deleteData")
public ResponseEntity<String> deleteData(@RequestBody User user) {
    System.out.println("~~~UserStart~~~~");
    System.out.println(user.getName());
    System.out.println(user.getPassword());
    System.out.println(user.getId());
    System.out.println("~~~UserStart~~~~");
    Optional<User> result = userService.getUsertById(user.getId());
    if(!result.isPresent()) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ユーザーはすでに存在しません");
    }
    userService.deleteUser(user.getId());
    return ResponseEntity.ok("削除に成功しました");
}
@GetMapping("/id")
public ResponseEntity<?> getUserById(@CookieValue(value = "jwttoken", required = false) String token) {
    // トークンの有効性を検証
    if (token == null || !this.jwtTokenProvider.validateToken(token)) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
    }
    // tokenから取得したclaimsからauth(権限)を取得している
    Claims claims = jwtTokenProvider.getUserAuthId(token);
    Integer Auth = claims.get("auth", Integer.class);

    if (Auth == 1) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Forbidden");
    }
    if (!authorizationService.hasAuthority(token, 0)) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
    }
    List<User> userList = userService.findAllUserSummaries();
    return ResponseEntity.ok(userList);
}
}
