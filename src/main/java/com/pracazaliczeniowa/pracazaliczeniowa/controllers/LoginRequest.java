package com.pracazaliczeniowa.pracazaliczeniowa.controllers;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
