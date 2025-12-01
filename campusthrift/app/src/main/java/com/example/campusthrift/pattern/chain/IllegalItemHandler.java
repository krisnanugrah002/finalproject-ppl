package com.example.campusthrift.pattern.chain;

import com.example.campusthrift.model.Product;

public class IllegalItemHandler extends ProductHandler {

    // Kata kunci sederhana untuk simulasi
    private static final String[] BANNED_WORDS = {"ganja", "narkoba", "senjata", "pistol", "obat", "sajam"};

    @Override
    public void handle(Product product) {
        boolean isIllegal = false;
        // Gabungkan nama dan deskripsi, lalu lowercase agar pengecekan mudah
        String content = (product.getName() + " " + product.getDescription()).toLowerCase();

        for (String word : BANNED_WORDS) {
            if (content.contains(word)) {
                isIllegal = true;
                break;
            }
        }

        if (isIllegal) {
            // LOGIC UTAMA CHAIN:
            // Jika ditemukan pelanggaran, stop rantai di sini & tandai produk.
            product.setStatus(Product.ProductStatus.UNDER_REVIEW);
            System.out.println("Chain of Responsibility: Produk ditandai UNDER_REVIEW karena mengandung kata: " + content);
        } else {
            // Jika aman, lanjutkan ke pengecekan berikutnya (jika ada)
            super.handle(product);
        }
    }
}