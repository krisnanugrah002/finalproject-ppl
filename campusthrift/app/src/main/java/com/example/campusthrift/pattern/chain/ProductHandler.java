package com.example.campusthrift.pattern.chain;

import com.example.campusthrift.model.Product;

public abstract class ProductHandler {
    protected ProductHandler nextHandler;

    // Method untuk menyambung rantai
    public void setNextHandler(ProductHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    // Method default: Oper ke handler berikutnya jika ada
    public void handle(Product product) {
        if (nextHandler != null) {
            nextHandler.handle(product);
        }
    }
}