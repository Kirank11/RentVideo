package com.example.rentvideo.dto;

import com.example.rentvideo.entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private Role role; // optional; default set in entity
}
