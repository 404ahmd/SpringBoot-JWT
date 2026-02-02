package com.ahmadibrahim.spring_jwt.DTO;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AuthResponse {
    private String username;
    private String token;
}
