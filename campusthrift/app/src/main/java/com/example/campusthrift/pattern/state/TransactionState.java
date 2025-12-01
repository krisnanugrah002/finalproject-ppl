package com.example.campusthrift.pattern.state;

import com.example.campusthrift.model.Transaction;

public interface TransactionState {
    // Behavior: Apa yang terjadi jika Seller menekan konfirmasi?
    void confirm(Transaction context);

    // Behavior: Apa yang terjadi jika Seller menekan tolak?
    void reject(Transaction context);

    // Behavior: Apa yang terjadi jika Seller scan QR?
    void scanQr(Transaction context);

    // Mengembalikan nama status untuk ditampilkan di UI
    String getStatusLabel();
}