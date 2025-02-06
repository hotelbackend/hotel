package com.pracazaliczeniowa.pracazaliczeniowa.controllers;

import com.pracazaliczeniowa.pracazaliczeniowa.model.DTO.AnimalDTO;
import com.pracazaliczeniowa.pracazaliczeniowa.model.DTO.ClientDTO;
import com.pracazaliczeniowa.pracazaliczeniowa.model.DTO.ClientInfo;
import com.pracazaliczeniowa.pracazaliczeniowa.services.AnimalService;
import com.pracazaliczeniowa.pracazaliczeniowa.services.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Set;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class ClientController {
    private final String REGISTER_PATH = "/api/register";
    private final String LOGIN_PATH = "/api/login";
    private final String LOGOUT_PATH = "/api/logout";

    private final ClientService clientService;

    @PostMapping(REGISTER_PATH)
    public ResponseEntity<Map<String, String>> registerNewClient(@RequestBody ClientDTO clientDTO) {
        clientService.registerNewClient(clientDTO);
        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
    }

    @PostMapping(LOGIN_PATH)
    public ClientInfo loginClient(@RequestBody LoginRequest loginRequest) {
        if(clientService.verifyLoginRequest(loginRequest)){
            return clientService.getClientInfoByEmail(loginRequest.getEmail());
        }
        throw new IllegalAccessError("Invalid email or password");
    }


        @PostMapping(LOGOUT_PATH)
        public ResponseEntity<Map<String, String>> logoutClient() {
            return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
        }


}
