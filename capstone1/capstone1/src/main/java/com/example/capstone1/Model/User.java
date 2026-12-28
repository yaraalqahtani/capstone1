package com.example.capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class User {




//. id (must not be empty).
    @NotEmpty(message =" user Id must not be empty" )
    private String userId;

//            . username (must not be empty, have to be more than 5 length long).
    @NotEmpty(message = "user name must not be empty")
    @Size(min = 5,message = "user name have to be more than 5 length long")
    private String userName;

//  . password (must not be empty, have to be more than 6 length long, must have
//characters and digits).
    @NotEmpty(message = "password must not be empty")
    @Size(min = 6,message = "have to be more than 6 length long")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$", message = "Password must contain both letters and digits")
    private String password;
//
//            . email (must not be empty, must be valid email).
    @NotEmpty(message = "email must not be empty")
    @Email(message = "must be valid email")
    private String email;
//            . role (must not be empty, have to be in ( "Admin","Customer")).
    @NotEmpty(message = "role must not be empty")
    @Pattern(regexp = "^(Admin|Customer)$")
    private String role;
//            · balance (must not be empty, have to be positive).
    @NotNull(message = "balance must not be empty")
    @Positive(message = " balance have to be positive")
    private double balance;


    private ArrayList<String>sendGifts=new ArrayList<>();
    private ArrayList<String>receivedGifts=new ArrayList<>();







}
