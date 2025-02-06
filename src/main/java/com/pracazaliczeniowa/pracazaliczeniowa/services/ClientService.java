package com.pracazaliczeniowa.pracazaliczeniowa.services;


import com.pracazaliczeniowa.pracazaliczeniowa.controllers.LoginRequest;
import com.pracazaliczeniowa.pracazaliczeniowa.model.Client;
import com.pracazaliczeniowa.pracazaliczeniowa.model.DTO.ClientDTO;
import com.pracazaliczeniowa.pracazaliczeniowa.model.DTO.ClientInfo;
import org.springframework.boot.autoconfigure.integration.IntegrationProperties;

import java.util.List;
import java.util.Optional;

public interface ClientService {

    boolean verifyLoginRequest(LoginRequest loginRequest);

    ClientInfo getClientInfoByEmail(String email);

    void registerNewClient(ClientDTO clientDTO);
}

