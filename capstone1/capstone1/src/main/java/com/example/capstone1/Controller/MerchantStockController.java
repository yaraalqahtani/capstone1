package com.example.capstone1.Controller;

import com.example.capstone1.Api.ApiResponse;
import com.example.capstone1.Model.MerchantStock;
import com.example.capstone1.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {
    private final MerchantStockService merchantStockService;

    //get
    @GetMapping("/get")
    public ResponseEntity<?> get() {
        ArrayList<MerchantStock> newArray = merchantStockService.get();
        return ResponseEntity.status(200).body(newArray);
    }

    //add
    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isAdded = merchantStockService.add(merchantStock);
        if (isAdded) {
            return ResponseEntity.status(200).body(new ApiResponse("Added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id already exist"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdate = merchantStockService.update(id, merchantStock);
        if (isUpdate) {
            return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        boolean isDelete = merchantStockService.delete(id);
        if (isDelete) {
            return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));

    }
     @PutMapping("/add-to-stocks/{productId}/{merchantId}/{amount}")

    public ResponseEntity<?>addToStocks(@PathVariable String productId, @PathVariable String merchantId, @PathVariable int amount) {
    int result=merchantStockService.addToStocks(productId,merchantId,amount);
    if(result==1){
        return ResponseEntity.status(200).body(new ApiResponse("add To Stocks successfully"));
    }
    if (result==2){
             return ResponseEntity.status(400).body(new ApiResponse("amount most be more than 0"));
         }
         return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }
}
