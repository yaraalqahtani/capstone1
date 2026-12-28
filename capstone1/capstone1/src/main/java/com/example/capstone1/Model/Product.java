package com.example.capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {

    @NotEmpty(message = "must not be empty")
    private String productId;
    @NotEmpty(message = " name must not be empty")
    @Size(min =3,message = " name have to be more than 3 length long")
    private String name;

    @NotNull(message = "price must not be empty ")
    @Positive
    private double price;
    @NotEmpty(message ="Id Category must not be empty" )
    private String categoryId;
    @PositiveOrZero
    private int usageDuration;
    @PositiveOrZero
    private int expiryDuration;


}
