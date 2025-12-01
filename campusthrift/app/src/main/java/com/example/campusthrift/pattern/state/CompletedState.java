package com.example.campusthrift.pattern.state;

import com.example.campusthrift.model.Transaction;

public class CompletedState implements TransactionState {

    @Override
    public void confirm(Transaction context) {
        throw new IllegalStateException("Transaksi sudah selesai.");
    }

    @Override
    public void reject(Transaction context) {
        throw new IllegalStateException("Transaksi sudah selesai.");
    }

    @Override
    public void scanQr(Transaction context) {
        throw new IllegalStateException("QR sudah digunakan.");
    }

    @Override
    public String getStatusLabel() {
        return "Selesai";
    }
}