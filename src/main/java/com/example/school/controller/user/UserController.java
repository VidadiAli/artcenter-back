package com.example.school.controller.user;

import com.example.school.dto.user.AllUsers;
import com.example.school.dto.user.UserCreate;
import com.example.school.dto.user.UserResponse;
import com.example.school.service.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/u")
public class UserController {
    private final UserService userService;
    @PostMapping("/create")
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreate data){
        UserResponse response=userService.createUser(data);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/getusers")
    public ResponseEntity<List<AllUsers>> getAllUsers(){
        List<AllUsers> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }


}
