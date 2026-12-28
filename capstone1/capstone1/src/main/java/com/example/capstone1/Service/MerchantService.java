package com.example.capstone1.Service;

import com.example.capstone1.Model.Merchant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantService {
    ArrayList<Merchant>merchantArrayList=new ArrayList<>();
    //get
    public ArrayList<Merchant>get(){
        return merchantArrayList;
    }
    //add
    public boolean add(Merchant merchant){
        for (Merchant merchant1:merchantArrayList){
            if(merchant1.getMerchantId().equals(merchant.getMerchantId())){
                return false;
            }
        }
        merchantArrayList.add( merchant);
        return true;
    }
    public boolean update(String id,Merchant merchant1){
        for (int i=0;i<merchantArrayList.size();i++){
            if (merchantArrayList.get(i).getMerchantId().equals(id)){
                merchantArrayList.set(i,merchant1);
                return true;
            }
        }
        return false;
    }
    public boolean delete(String id){
        for (int i=0;i<merchantArrayList.size();i++){
            if (merchantArrayList.get(i).getMerchantId().equals(id)){
                merchantArrayList.remove(i);
                return true;
            }
        }
        return false;
    }

}
