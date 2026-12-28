package com.example.capstone1.Controller;

import com.example.capstone1.Api.ApiResponse;
import com.example.capstone1.Model.Category;
import com.example.capstone1.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    //get
    @GetMapping("/get")
    public ResponseEntity<?>get(){
        ArrayList<Category>newArray=categoryService.get();
        return ResponseEntity.status(200).body(newArray);
    }
    //add
    @PostMapping("/add")
    public ResponseEntity<?>add(@RequestBody@Valid Category category, Errors errors){
        if(errors.hasErrors()){
           String message= errors.getFieldError().getDefaultMessage();
           return ResponseEntity.status(400).body(message);
        }
        boolean isAdded=categoryService.add(category);
        if (isAdded){
            return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id already exists"));
    }
    //update
    @PutMapping("/update/{id}")
    public ResponseEntity<?>update(@PathVariable String id,@RequestBody@Valid Category category,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated=categoryService.update(id,category);
        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }
    //delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>delete(@PathVariable String id){
        boolean isDeleted=categoryService.delete(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("delete successfully "));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }
}
