package com.pracazaliczeniowa.pracazaliczeniowa.model.DTO;

import lombok.Data;

@Data
public class ClientDTO {
    private String first_name;
    private String last_name;
    private String email;
    private String phone;
    private String password;
}
