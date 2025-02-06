package com.pracazaliczeniowa.pracazaliczeniowa.services;


import com.pracazaliczeniowa.pracazaliczeniowa.controllers.LoginRequest;
import com.pracazaliczeniowa.pracazaliczeniowa.model.Client;
import com.pracazaliczeniowa.pracazaliczeniowa.model.DTO.ClientDTO;
import com.pracazaliczeniowa.pracazaliczeniowa.model.DTO.ClientInfo;
import com.pracazaliczeniowa.pracazaliczeniowa.repositores.ClientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.integration.IntegrationProperties;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService{
    private final ClientRepository clientRepository;



    @Override
    @Transactional
    public boolean verifyLoginRequest(LoginRequest loginRequest) {
        Optional<Client> client= clientRepository.findByEmail(loginRequest.getEmail());
        if(client.isPresent()){
            return client.get().getPassword().equals(loginRequest.getPassword());
        }
        return false;
    }

    @Override
    @Transactional
    public ClientInfo getClientInfoByEmail(String email) {
        Optional<Client> clientOptional= clientRepository.findByEmail(email);
        if(clientOptional.isPresent()){
            Client client=clientOptional.get();
            ClientInfo clientInfo=new ClientInfo();
            clientInfo.setId(client.getId());
            clientInfo.setEmail(client.getEmail());
            clientInfo.setFirst_name(client.getFirstName());
            clientInfo.setLast_name(client.getLastName());
            return clientInfo;
        }
        throw new IllegalArgumentException("Object do not exist");
    }

    @Override
    @Transactional
    public void registerNewClient(ClientDTO clientDTO) {
        if(clientDTO.getEmail()==null){
            throw new IllegalArgumentException("Invalid email format");
        }
        if(clientDTO.getPassword()==null){
            throw new IllegalArgumentException("Invalid password");
        }
        if(clientDTO.getFirst_name()==null){
            throw new IllegalArgumentException("Invalid first name");
        }
        if(clientDTO.getLast_name()==null){
            throw new IllegalArgumentException("Invalid last name");
        }
        if(clientDTO.getPhone()==null){
            throw new IllegalArgumentException("Invalid email");
        }
        if(clientRepository.findByEmail(clientDTO.getEmail()).isPresent()){
            throw new IllegalArgumentException("Email already registered");
        }
        if(clientDTO.getEmail().isBlank()){
            throw new IllegalArgumentException("Invalid email format");
        }
        if(clientDTO.getPassword().isBlank()){
            throw new IllegalArgumentException("Invalid password");
        }
        if(clientDTO.getFirst_name().isBlank()){
            throw new IllegalArgumentException("Invalid first name");
        }
        if(clientDTO.getLast_name().isBlank()){
            throw new IllegalArgumentException("Invalid last name");
        }
        if(clientDTO.getPhone().isBlank()){
            throw new IllegalArgumentException("Invalid email");
        }
        Client client=new Client();
        client.setPassword(clientDTO.getPassword());
        client.setEmail(clientDTO.getEmail());
        client.setPhone(clientDTO.getPhone());
        client.setFirstName(clientDTO.getFirst_name());
        client.setLastName(clientDTO.getLast_name());
        clientRepository.save(client);
    }
}
