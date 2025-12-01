package com.example.campusthrift.pattern.chain;

import com.example.campusthrift.model.Product;

public class ProductValidator {

    private ProductHandler rootHandler;

    public ProductValidator() {
        // MENYUSUN RANTAI (CHAIN SETUP)
        // Di sini kita menentukan urutan pemeriksaan.

        // 1. Handler pertama: Cek barang ilegal
        rootHandler = new IllegalItemHandler();

        // Jika nanti kamu mau nambah filter (misal: Cek Harga Tidak Masuk Akal),
        // tinggal buat class baru (ex: PriceHandler) dan sambungkan:
        // ProductHandler priceHandler = new PriceHandler();
        // rootHandler.setNextHandler(priceHandler);
    }

    public void validate(Product product) {
        // Set default status 'PUBLISHED' (Lolos) sebelum diperiksa
        product.setStatus(Product.ProductStatus.PUBLISHED);

        // Jalankan rantai pemeriksaan
        rootHandler.handle(product);
    }
}