package com.ahmadibrahim.spring_jwt.Controller;

import com.ahmadibrahim.spring_jwt.DTO.AuthRequest;
import com.ahmadibrahim.spring_jwt.DTO.AuthResponse;
import com.ahmadibrahim.spring_jwt.DTO.RegisterRequest;
import com.ahmadibrahim.spring_jwt.Services.Authservice;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final Authservice authservice;
    @GetMapping(
            "/hello"
    )
    public String index(){
        return "Helloworld";
    }

    @PostMapping(
            path = "/register",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<String>register(@RequestBody RegisterRequest request){
        authservice.register(request);
        return ResponseEntity.ok().body("OK");
    }

    @PostMapping(
            path = "/login",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest){
        try{
            AuthResponse authResponse = authservice.login(authRequest);
            return ResponseEntity.ok().body(authResponse);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("Error", "Login gagal" + e.getMessage()));
        }
    }
}
