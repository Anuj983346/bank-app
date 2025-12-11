package com.example.bank.controller;

import com.example.bank.model.User;
import com.example.bank.repo.UserRepository;
import com.example.bank.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil){
        this.userRepo = userRepo; this.passwordEncoder = passwordEncoder; this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String,String> body){
        String username = body.get("username"); String password = body.get("password");
        if (username==null||password==null) return ResponseEntity.badRequest().body(Map.of("msg","username/password required"));
        if (userRepo.findByUsername(username).isPresent()) return ResponseEntity.badRequest().body(Map.of("msg","username exists"));
        User u = new User(username, passwordEncoder.encode(password), "ROLE_USER"); userRepo.save(u);
        return ResponseEntity.ok(Map.of("msg","registered"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body){
        String username = body.get("username"); String password = body.get("password");
        var opt = userRepo.findByUsername(username);
        if (opt.isEmpty()) return ResponseEntity.status(401).body(Map.of("msg","invalid credentials"));
        User u = opt.get();
        if (!passwordEncoder.matches(password, u.getPassword())) return ResponseEntity.status(401).body(Map.of("msg","invalid credentials"));
        String token = jwtUtil.generateToken(u.getUsername(), u.getRole());
        return ResponseEntity.ok(Map.of("token", token));
    }
}
