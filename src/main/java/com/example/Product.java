package com.example;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Product {
    private int id;
    private String name;
    private double price;

    @Override
    public String toString(){
        return "Product{id=" + id + ", name=" + name + ", price=" + price + "}";
    }
}
