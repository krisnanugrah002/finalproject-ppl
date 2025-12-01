package com.example.campusthrift.pattern.state;

import com.example.campusthrift.model.Transaction;

public class ReadyToMeetState implements TransactionState {

    @Override
    public void confirm(Transaction context) {
        throw new IllegalStateException("Pesanan sudah dikonfirmasi sebelumnya.");
    }

    @Override
    public void reject(Transaction context) {
        // Opsional: Sebenarnya bisa batal, tapi di aturan "Simple" PPL kamu,
        // hanya Timer System yang meng-cancel otomatis jika telat.
        throw new IllegalStateException("Pesanan sudah Deal. Tidak bisa tolak manual (tunggu expired sistem).");
    }

    @Override
    public void scanQr(Transaction context) {
        // Logika Utama: QR discan -> Transaksi Selesai -> Uang Cair
        System.out.println("QR Code Valid! Dana diteruskan ke Penjual.");
        context.setState(new CompletedState());
    }

    @Override
    public String getStatusLabel() {
        return "Siap COD";
    }
}