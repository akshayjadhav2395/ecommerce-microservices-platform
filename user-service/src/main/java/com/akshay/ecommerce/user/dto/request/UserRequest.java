package com.akshay.ecommerce.user.dto.request;


import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {

    @Size(max = 100)
    @NotBlank(message = "firstname is required !")
    private String firstName;

    @Size(max = 100)
    @NotBlank(message = "lastname is required !")
    private String lastName;

    @Email(message = "Please provide a valid email !")
    @NotBlank(message = "email is required !")
    @Size(max = 150)
    private String email;

    @NotBlank(message = "Password is required !")
    @Size(min = 8, max = 200, message = "Password must contain at least 8 characters")
    private String password;

    @Size(max = 15)
    private String phone;

}
