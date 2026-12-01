package com.example.school.controller.admin;

import com.example.school.dto.admin.CreateAdmin;
import com.example.school.dto.admin.CreateResponse;
import com.example.school.service.admin.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService adminService;

   @PostMapping("/create")
    public ResponseEntity<CreateResponse> createAdmin(@Valid @RequestBody CreateAdmin dto){
       CreateResponse response = adminService.createAdminInService(dto);
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
   }
}
