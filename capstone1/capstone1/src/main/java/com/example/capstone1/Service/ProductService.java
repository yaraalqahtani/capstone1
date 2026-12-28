package com.example.capstone1.Service;

import com.example.capstone1.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ProductService {
    private final ArrayList<Product>productArrayList=new ArrayList<>();
    //get
    public ArrayList<Product>get(){
        return productArrayList;
    }
    //add
    public boolean add(Product product1){
        for (Product product:productArrayList){
            if (product.getProductId().equals(product1.getProductId())){
                return false;
            }
        }
        productArrayList.add(product1);
        return true;

    }
    //update
    public boolean update(String id,Product product){
        for(int i=0;i<productArrayList.size();i++){
            if (productArrayList.get(i).getProductId().equals(id)){
                productArrayList.set(i,product);
                return true;
            }
        }
        return false;
    }
    //delete
    public boolean delete(String id){
        for(int i=0;i<productArrayList.size();i++){
            if (productArrayList.get(i).getProductId().equals(id)){
                productArrayList.remove(i);
                return true;
            }
        }
        return false;
    }
}
