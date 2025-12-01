package com.example.campusthrift.pattern.state;

import com.example.campusthrift.model.Transaction;

public class DeclinedState implements TransactionState {

    @Override
    public void confirm(Transaction context) {
        throw new IllegalStateException("Transaksi sudah ditolak.");
    }

    @Override
    public void reject(Transaction context) {
        throw new IllegalStateException("Transaksi sudah ditolak.");
    }

    @Override
    public void scanQr(Transaction context) {
        throw new IllegalStateException("Transaksi batal.");
    }

    @Override
    public String getStatusLabel() {
        return "Ditolak";
    }
}