package com.example.service.impl;

import com.example.Product;
import com.example.service.ProductOperation;

import java.util.*;

public class ProductService implements ProductOperation {

    private Map<Integer, Product> productMap = new HashMap<>();
    @Override
    public void addProduct(Product product) throws Exception {
        if(productMap.containsKey(product.getId())){
            throw new Exception("Product with ID " +product.getId() +" already exists..!!");
        }
        productMap.put(product.getId(), product);
    }

    @Override
    public Product getProduct(int id) throws Exception {
        if(!productMap.containsKey(id)){
            throw new Exception("Product with ID " +id +" does not exists..!!");
        }
        return productMap.get(id);
    }

    @Override
    public void updateProduct(int id, String name, double price) throws Exception {
        if(!productMap.containsKey(id)){
            throw new Exception("Product with ID " +id +" does not exists..!!");
        }
        Product product = productMap.get(id);
        product.setName(name);
        product.setPrice(price);
    }

    @Override
    public void deleteProduct(int id) throws Exception {
        if(!productMap.containsKey(id)){
            throw new Exception("Product with ID " +id +" does not exists..!!");
        }
        productMap.remove(id);
    }

    @Override
    public void displayAll() {
        if(productMap.isEmpty()){
            System.out.println("No products found.");
        }else{
            productMap.values().forEach(System.out::println);
        }
    }

    @Override
    public void sortByPrice() {
        List<Product> productList = new ArrayList<>(productMap.values());
        productList.sort(Comparator.comparingDouble(Product::getPrice));
        IO.println("Products sorted by price:");
        productList.forEach(System.out::println);
    }

    @Override
    public void sortByName() {

        List<Product> productList = new ArrayList<>(productMap.values());
        productList.sort(Comparator.comparing(Product::getName));
        IO.println("Products sorted by name:");
        productList.forEach(System.out::println);

    }
}
