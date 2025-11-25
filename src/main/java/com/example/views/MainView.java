package com.example.views;

import java.util.List;

import com.example.models.Product;

public class MainView {
    public void showProducts(List<Product> products){
        System.out.printf("%3s %10s %6s %12s %20s\n","Id","Name","Price","Quantity","Description");
        products.forEach((product)->{
            System.out.printf("%3d %10s %6.2f %12d %20s\n",product.getId(),product.getName(),product.getPrice(),product.getQuantity(),product.getDescription());
        });
    }
}
