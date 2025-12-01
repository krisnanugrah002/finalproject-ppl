package com.example.campusthrift.model;

import com.example.campusthrift.pattern.state.PendingState;
import com.example.campusthrift.pattern.state.TransactionState;

import java.io.Serializable;
import java.util.Date;

/**
 * Model class untuk Transaksi.
 * Bertindak sebagai CONTEXT dalam State Pattern.
 * Tidak lagi menggunakan if-else untuk status, tapi mendelegasikan ke objek State.
 */
public class Transaction implements Serializable {
    private String id;
    private Product product;
    private User buyer;
    private User seller;
    private Date transactionDate;

    private Date codSchedule;
    private String location;

    // --- BAGIAN YANG DIPERBAIKI ADA DI BAWAH INI ---
    // Tambahkan 'transient' agar tidak Crash saat pindah activity
    private transient TransactionState state;

    // String label tetap disimpan untuk kebutuhan display sederhana di list adapter
    // Namun logic utama ada di objek 'state'
    private String statusLabel;

    public Transaction(String id, Product product, User buyer, User seller, Date transactionDate) {
        this.id = id;
        this.product = product;
        this.buyer = buyer;
        this.seller = seller;
        this.transactionDate = transactionDate;

        // Default State saat dibuat = Pending
        this.state = new PendingState();
        this.statusLabel = state.getStatusLabel();
    }

    // --- State Pattern Methods ---

    public void setState(TransactionState newState) {
        this.state = newState;
        this.statusLabel = newState.getStatusLabel(); // Sync label
    }

    public TransactionState getState() {
        // Safety check jika object baru direstore dari mock data/intent
        // Karena 'transient', state akan null saat Activity baru dibuka.
        // Kita isi ulang state-nya berdasarkan statusLabel.
        if (state == null) {
            reloadStateFromLabel();
        }
        return state;
    }

    // Mendelegasikan aksi ke State yang aktif
    public void confirm() {
        getState().confirm(this);
    }

    public void reject() {
        getState().reject(this);
    }

    public void scanQr() {
        getState().scanQr(this);
    }

    // Helper untuk mengembalikan state object berdasarkan label text (Mock Data persistence issue)
    private void reloadStateFromLabel() {
        if (statusLabel == null) statusLabel = "Pending";

        switch (statusLabel) {
            case "Siap COD":
                this.state = new com.example.campusthrift.pattern.state.ReadyToMeetState();
                break;
            case "Selesai":
                this.state = new com.example.campusthrift.pattern.state.CompletedState();
                break;
            case "Ditolak":
                this.state = new com.example.campusthrift.pattern.state.DeclinedState();
                break;
            case "Dibatalkan Sistem":
                this.state = new com.example.campusthrift.pattern.state.CancelledState();
                break;
            default:
                this.state = new PendingState();
                break;
        }
    }

    // --- Standard Getters/Setters ---
    public String getId() { return id; }
    public Product getProduct() { return product; }
    public User getBuyer() { return buyer; }
    public User getSeller() { return seller; }
    public Date getTransactionDate() { return transactionDate; }

    public Date getCodSchedule() { return codSchedule; }
    public void setCodSchedule(Date codSchedule) { this.codSchedule = codSchedule; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatusLabel() { return statusLabel; }

    // Setter ini khusus untuk MockData initialization saja
    public void setStatusLabel(String statusLabel) {
        this.statusLabel = statusLabel;
        reloadStateFromLabel();
    }
}