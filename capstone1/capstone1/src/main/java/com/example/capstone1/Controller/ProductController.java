package com.example.capstone1.Controller;

import com.example.capstone1.Api.ApiResponse;
import com.example.capstone1.Model.Product;
import com.example.capstone1.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    //get
    @GetMapping("/get")
    public ResponseEntity<?>get(){
        ArrayList<Product>newArray=productService.get();
        return ResponseEntity.status(200).body(newArray);
    }
    //add
    @PostMapping("/add")
    public ResponseEntity<?>add(@RequestBody Product product, Errors errors){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isAdded=productService.add(product);
        if (isAdded){
            return ResponseEntity.status(200).body(new ApiResponse("Added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id already exists"));
    }
    //update
    @PutMapping("/update/{id}")
    public ResponseEntity<?>update(@PathVariable String id, @RequestBody @Valid Product product,Errors errors){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated=productService.update(id,product);
        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("update successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));

    }
    //delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>delete(@PathVariable String id){
        boolean isDelete=productService.delete(id);
        if (isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));

        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }





}
