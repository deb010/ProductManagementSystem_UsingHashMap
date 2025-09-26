package com.example.service;

import com.example.Product;

public interface ProductOperation {

    void addProduct(Product product) throws Exception;
    Product getProduct(int id) throws Exception;
    void updateProduct(int id , String name , double price) throws Exception;
    void deleteProduct(int id) throws Exception;
    void displayAll();
    void sortByPrice();
    void sortByName();

}
