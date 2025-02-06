package com.pracazaliczeniowa.pracazaliczeniowa.model.DTO;

import lombok.Data;

@Data
public class ClientInfo {
    private Long id;
    private String first_name;
    private String last_name;
    private String email;

}
