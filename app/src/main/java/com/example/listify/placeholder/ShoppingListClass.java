package com.example.listify.placeholder;

import java.io.Serializable;
import java.util.ArrayList;

public class ShoppingListClass implements Serializable {
        private String name;
        private ArrayList<String> products;

        public ShoppingListClass(String name) {
            this.name = name;
            this.products = new ArrayList<>();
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
