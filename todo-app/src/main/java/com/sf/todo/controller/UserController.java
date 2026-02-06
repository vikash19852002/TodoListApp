package com.sf.todo.controller;

import com.sf.todo.dto.UserLoginRequest;
import com.sf.todo.dto.UserLoginResponse;
import com.sf.todo.dto.UserRegisterRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * This class servers request for all User API request.
 * @author  Vikas Kumar
 */

@RestController
@RequestMapping("/api/user/")
public class UserController {

    @PostMapping("create")
    public ResponseEntity<String> create(@Valid @RequestBody UserRegisterRequest userRegisterRequest) {
        // Save user in DB here.
        return ResponseEntity.ok("User registration is successful!!");
    }

    @PostMapping("login")
    public ResponseEntity<UserLoginResponse> login(@Valid @RequestBody UserLoginRequest userLoginRequest) {
        // Check DB and generate token
        String token = "324-234-234-32-4";
        return ResponseEntity.ok(new UserLoginResponse(userLoginRequest.getUserName(), token));
    }

}
