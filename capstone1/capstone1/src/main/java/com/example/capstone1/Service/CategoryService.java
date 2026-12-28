package com.example.capstone1.Service;

import com.example.capstone1.Model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {
    ArrayList<Category>categoryArrayList=new ArrayList<>();

    public ArrayList<Category>get(){
        return categoryArrayList;
    }
    public boolean add(Category category){
        for (Category category1:categoryArrayList){
            if (category1.getCategoryId().equals(category.getCategoryId())){
                return false;
            }
        }
        categoryArrayList.add(category);
        return true;
    }
    public boolean update(String id,Category category){
        for (int i=0;i<categoryArrayList.size();i++){
            if(categoryArrayList.get(i).getCategoryId().equals(id)){
                categoryArrayList.set(i,category);
                return true;
            }
        }
        return false;
    }
    public boolean delete(String id){
        for (int i=0;i<categoryArrayList.size();i++){
            if(categoryArrayList.get(i).getCategoryId().equals(id)){
                categoryArrayList.remove(i);
                return true;
            }
        }
        return false;
    }
}
