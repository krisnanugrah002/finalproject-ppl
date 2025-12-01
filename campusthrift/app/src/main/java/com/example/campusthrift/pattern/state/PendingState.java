package com.example.campusthrift.pattern.state;

import com.example.campusthrift.model.Transaction;

public class PendingState implements TransactionState {

    @Override
    public void confirm(Transaction context) {
        // Logika: Ubah state ke ReadyToMeet
        System.out.println("Seller menerima pesanan. Status berubah ke Siap COD.");
        context.setState(new ReadyToMeetState());
    }

    @Override
    public void reject(Transaction context) {
        // Logika: Ubah state ke Declined
        System.out.println("Seller menolak pesanan.");
        context.setState(new DeclinedState());
    }

    @Override
    public void scanQr(Transaction context) {
        // Logika: Tidak valid. Belum janjian kok mau scan?
        throw new IllegalStateException("Tidak bisa Scan QR saat status masih Pending.");
    }

    @Override
    public String getStatusLabel() {
        return "Menunggu Konfirmasi";
    }
}