package com.example.campusthrift.pattern.state;

import com.example.campusthrift.model.Transaction;

public class CancelledState implements TransactionState {

    @Override
    public void confirm(Transaction context) { throw new IllegalStateException("Transaksi Batal/Expired."); }
    @Override
    public void reject(Transaction context) { throw new IllegalStateException("Transaksi Batal/Expired."); }
    @Override
    public void scanQr(Transaction context) { throw new IllegalStateException("Transaksi Batal/Expired."); }

    @Override
    public String getStatusLabel() {
        return "Dibatalkan Sistem";
    }
}