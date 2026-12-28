package com.example.capstone1.Controller;

import com.example.capstone1.Api.ApiResponse;
import com.example.capstone1.Model.User;
import com.example.capstone1.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor

public class UserController {
    private final UserService userService;
    //get
    @GetMapping("/get")
    public ResponseEntity<?>get(){
        ArrayList<User>newArray=userService.get();
        return ResponseEntity.status(200).body(newArray);
    }
    @PostMapping("/add")
    public ResponseEntity<?>add(@RequestBody@Valid User user, Errors errors){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isAdded=userService.add(user);
        if (isAdded){
            return ResponseEntity.status(200).body(new ApiResponse("Added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id already exists"));
    }
    //update
    @PutMapping("/update/{id}")
    public ResponseEntity<?>update(@PathVariable String id, @RequestBody @Valid User user, Errors errors){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated=userService.update(id,user);
        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("update successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));

    }
    //delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>delete(@PathVariable String id){
        boolean isDelete=userService.delete(id);
        if (isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));

        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }
    @PostMapping("/buy-product/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?>buyProduct(@PathVariable String userId,@PathVariable String productId, @PathVariable String merchantId){
        int result=userService.buyProduct(userId,productId,merchantId);
        switch (result){
            case 1:return ResponseEntity.status(200).body(new ApiResponse("payment Successfully"));
            case 2:return ResponseEntity.status(400).body(new ApiResponse("user not found"));
            case 3:return ResponseEntity.status(400).body(new ApiResponse("product not found"));
            case 4:return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
            case 5:return ResponseEntity.status(400).body(new ApiResponse(" product not available at merchant"));
            case 6:return ResponseEntity.status(400).body(new ApiResponse(" out of stock"));
            case 7:return ResponseEntity.status(400).body(new ApiResponse(" not enough balance "));

        }
        return ResponseEntity.status(400).body(new ApiResponse("bad request"));
    }
    @PostMapping("/send-gift/{senderId}/{receiverId}/{productId}/{merchantId}/{message}/{anonymous}")
    public ResponseEntity<?>sendGift(@PathVariable String senderId, @PathVariable String receiverId,@PathVariable String productId, @PathVariable String merchantId,@PathVariable String message,@PathVariable  boolean anonymous){
        int result=userService.sendGift(senderId,receiverId,productId,merchantId,message,anonymous);
        switch (result){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("send Gift Successfully"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("user not found"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("product not found"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("product not available at merchant"));
            case 6:
                return ResponseEntity.status(400).body(new ApiResponse("out of stock"));
            case 7:
                return ResponseEntity.status(400).body(new ApiResponse("not enough balance"));
            case 8:
                return ResponseEntity.status(400).body(new ApiResponse("sender not found"));
            case 9:
                return ResponseEntity.status(400).body(new ApiResponse("receiver not found"));
            case 10:
                return ResponseEntity.status(400).body(new ApiResponse("can not send gift to yourself"));

        }
        return ResponseEntity.status(400).body(new ApiResponse("bad request"));
    }

    @GetMapping("/getAllGifts")
    public ResponseEntity<?>getAllGifts(){
        ArrayList<String>result=userService.getAllGifts();
        return ResponseEntity.status(200).body(result);
    }



    //updateGiftMessage
    @PutMapping("/update-gift-message/{giftId}/{senderId}/{newMessage}")
    public ResponseEntity<?>updateGiftMessage(@PathVariable String giftId, @PathVariable String senderId, @PathVariable String newMessage){
        int result=userService.updateGiftMessage(giftId,senderId,newMessage);
        switch (result){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("update Gift Message done"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("gift not found"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("You are not sender"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Cannot update the message. The gift may have already been sent or canceled"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("bad request"));
    }

    @GetMapping("/viewGift/{giftId}")
    public ResponseEntity<?>viewGift(@PathVariable String giftId){
        String result=userService.viewGift(giftId);
        if (result==null){
            return ResponseEntity.status(400).body(new ApiResponse("not found"));
        }
        return ResponseEntity.status(200).body(result);

    }


    @PutMapping("/cancelGift/{giftId}/{senderId}")
    public ResponseEntity<?> cancelGift(@PathVariable String giftId,@PathVariable String senderId){
        int result=userService.cancelGift(giftId,senderId);
        switch (result) {
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse(" Gift canceled done "));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse(" Gift not found "));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse(" you are not the sender "));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse(" Gift  already canceled or Received "));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse(" user,product or stock not found"));


        }

        return ResponseEntity.status(400).body(new ApiResponse("bad request"));

    }
    @PutMapping("/resend-gift/{giftId}/{senderId}")
    public ResponseEntity<?>resendGift(@PathVariable String giftId,@PathVariable String senderId){
        int result=userService.resendGift(giftId,senderId);
        switch (result){
            case 1:return ResponseEntity.status(200).body(new ApiResponse("Resend Gift done "));
            case 2:return ResponseEntity.status(400).body(new ApiResponse("Gift not found"));
            case 3:return ResponseEntity.status(400).body(new ApiResponse("You are not the sender"));
            case 4:return ResponseEntity.status(400).body(new ApiResponse("Gift not canceled"));
            case 5:return ResponseEntity.status(400).body(new ApiResponse("user,product or stock not found"));
            case 6:return ResponseEntity.status(400).body(new ApiResponse("not enough balance"));
            case 7:return ResponseEntity.status(400).body(new ApiResponse("out of stock"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("bad request"));

    }
@PutMapping("/gift-received/{giftId}/{receivedId}")
    public ResponseEntity<?>giftReceived(@PathVariable String giftId,@PathVariable String receivedId){
        int result=userService.giftReceived(giftId,receivedId);
        switch (result){
            case 1:return ResponseEntity.status(200).body(new ApiResponse("gift Received successfully"));
            case 2:return ResponseEntity.status(400).body(new ApiResponse("Gift not found"));
            case 3:return ResponseEntity.status(400).body(new ApiResponse("you are not the receiver"));
            case 4:return ResponseEntity.status(400).body(new ApiResponse("Gift is not sent"));
        }
    return ResponseEntity.status(400).body(new ApiResponse("bad request"));
}

}
