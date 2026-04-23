package com.aeropuerto.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReenviarTokenRequest {

    @NotBlank
    @Email
    private String email;

}
