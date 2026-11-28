package com.example.listify.placeholder;

import java.io.Serializable;
import java.util.ArrayList;

public class ShoppingListClass implements Serializable {
    String name;
    ArrayList<String>products=new ArrayList<>();

    public ShoppingListClass(String name) {
        this.name = name;
        this.products = products;
    }

    public void removeProduct(int i){
        products.remove(i);
    }
public void addProduct(String product){
        products.add(product);
}
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<String> getProducts() {
        return products;
    }

    public void setProducts(ArrayList<String> products) {
        this.products = products;
    }
}
