package com.example.capstone1.Service;

import com.example.capstone1.Model.MerchantStock;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantStockService {
    ArrayList<MerchantStock> merchantStockArrayList = new ArrayList<>();

    //get
    public ArrayList<MerchantStock> get() {
        return merchantStockArrayList;
    }

    //add
    public boolean add(MerchantStock merchantStock1) {
        for (MerchantStock merchantStock : merchantStockArrayList) {
            if (merchantStock.getMerchantId().equals(merchantStock1.getMerchantId())&&merchantStock.getProductId().equals(merchantStock1.getProductId())) {
                return false;
            }
        }
        merchantStockArrayList.add(merchantStock1);
        return true;
    }

    //update
    public boolean update(String id, MerchantStock merchantStock1) {
        for (int i = 0; i < merchantStockArrayList.size(); i++) {
            if (merchantStockArrayList.get(i).getMerchantStockId().equals(id)) {
                merchantStockArrayList.set(i, merchantStock1);
                return true;
            }
        }
        return false;
    }

    //delete
    public boolean delete(String id) {
        for (int i = 0; i < merchantStockArrayList.size(); i++) {
            if (merchantStockArrayList.get(i).getMerchantStockId().equals(id)) {
                merchantStockArrayList.remove(i);
                return true;
            }
        }
        return false;
    }

    //    add more stocks
    public int addToStocks(String productId, String merchantId, int amount) {
        if (amount<=0){
            return 2;
        }
        for (int i = 0; i < merchantStockArrayList.size(); i++) {
            if (merchantStockArrayList.get(i).getMerchantId().equals(merchantId) && merchantStockArrayList.get(i).getProductId().equals(productId)) {
                int newStock = merchantStockArrayList.get(i).getStock() + amount;
                merchantStockArrayList.get(i).setStock(newStock);
                return 1;
            }
        }
        return 3;
    }

}
