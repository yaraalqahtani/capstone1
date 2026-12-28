package com.example.capstone1.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {
//    · id (must not be empty).
    @NotEmpty(message = "MerchantStock Id must not be empty")
    private String merchantStockId;
//            · productid (must not be empty).
    @NotEmpty(message = "product id must not be empty")
    private String productId;
//            . merchantid (must not be empty).
    @NotEmpty(message = "Merchant Id must not be empty")
    private String merchantId;
//            . stock (must not be empty, have to be more than 10 at start).
    @NotNull(message ="must not be empty" )
    private int stock=10;

}
