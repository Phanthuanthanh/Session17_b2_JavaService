package com.example.b2.controller;

import com.example.b2.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class InventoryController {

    private final JwtTokenProvider tokenProvider;

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        if ("admin".equals(username) && "123456".equals(password)) {
            String token = tokenProvider.generateToken(username);
            return ResponseEntity.ok(Map.of("accessToken", token));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Tài khoản hoặc mật khẩu sai!");
    }

    @GetMapping("/inventory/products")
    public ResponseEntity<?> getProducts() {
        return ResponseEntity.ok(Map.of("status", "Thành công", "data", "Danh sách hàng tồn kho thực tế"));
    }
}