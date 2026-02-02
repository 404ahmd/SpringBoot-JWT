package com.ahmadibrahim.spring_jwt.Services;

import com.ahmadibrahim.spring_jwt.DTO.AuthRequest;
import com.ahmadibrahim.spring_jwt.DTO.AuthResponse;
import com.ahmadibrahim.spring_jwt.DTO.RegisterRequest;
import com.ahmadibrahim.spring_jwt.Model.User;
import com.ahmadibrahim.spring_jwt.Repository.UserRepository;
import com.ahmadibrahim.spring_jwt.Security.BCrypt;
import jakarta.transaction.Transactional;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class Authservice {
    private final UserRepository userRepository;
    private final TokenServices tokenServices;
    private final Validator validator;

    @Transactional
    public AuthResponse login(AuthRequest authRequest){
        validator.validate(authRequest);

        User user = userRepository.findByEmail(authRequest.getEmail())
                .orElseThrow(()->new RuntimeException("User tidak ditemukan"));

        if (BCrypt.checkpw(authRequest.getPassword(), user.getPassword())){
            String token = tokenServices.create(user);
            return AuthResponse.builder()
                    .token(token)
                    .username(user.getUsername()).build();
        }else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password wrong");
        }
    }

    @Transactional
    public void register(RegisterRequest request){
        validator.validate(request);
        if (userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email sudah terdaftar");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(BCrypt.hashpw(request.getPassword(), BCrypt.gensalt()));

        userRepository.save(user);
    }
}
