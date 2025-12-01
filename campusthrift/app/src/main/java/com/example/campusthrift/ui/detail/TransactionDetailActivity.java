package com.example.campusthrift.ui.detail;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.campusthrift.R;
import com.example.campusthrift.data.MockDataSource;
import com.example.campusthrift.model.Transaction;
import com.example.campusthrift.model.User;
import com.example.campusthrift.pattern.state.TransactionState;
import com.example.campusthrift.utils.CurrencyUtils;

public class TransactionDetailActivity extends AppCompatActivity {

    private Transaction transaction;
    private User currentUser;

    // UI Components
    private TextView tvProductInfo, tvStatus, tvLocation;
    private Button btnShowQr, btnScanQr, btnConfirm, btnReject;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_detail);

        // 1. Ambil Data dari Intent
        transaction = (Transaction) getIntent().getSerializableExtra("TRANSACTION_DATA");
        currentUser = MockDataSource.getInstance().getCurrentUser();

        if (transaction == null) {
            Toast.makeText(this, "Data Error", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 2. Init Views
        tvProductInfo = findViewById(R.id.tv_product_info);
        tvStatus = findViewById(R.id.tv_current_status);
        tvLocation = findViewById(R.id.tv_location_detail);

        btnShowQr = findViewById(R.id.btn_show_qr);
        btnScanQr = findViewById(R.id.btn_scan_qr);
        btnConfirm = findViewById(R.id.btn_confirm_order);
        btnReject = findViewById(R.id.btn_reject_order);

        // 3. Populate Data Awal
        String info = transaction.getProduct().getName() + " - " +
                CurrencyUtils.toRupiah(transaction.getProduct().getPrice());
        tvProductInfo.setText(info);

        if (transaction.getLocation() != null) {
            tvLocation.setText(transaction.getLocation());
        }

        // 4. Setup Listeners (Menghubungkan Tombol ke State Pattern)
        setupListeners();

        // 5. Update Tampilan Berdasarkan State & Role
        refreshUiState();
    }

    private void refreshUiState() {
        // Ambil State terbaru dari object Transaction
        TransactionState currentState = transaction.getState();
        String stateLabel = currentState.getStatusLabel();

        tvStatus.setText("Status: " + stateLabel);

        // Reset Visibility (Sembunyikan semua dulu)
        btnShowQr.setVisibility(View.GONE);
        btnScanQr.setVisibility(View.GONE);
        btnConfirm.setVisibility(View.GONE);
        btnReject.setVisibility(View.GONE);

        // LOGIC UI BERDASARKAN ROLE & STATE
        // Ini adalah implementasi State Pattern di layer UI

        boolean isSeller = currentUser.getRole() == User.Role.SELLER;
        boolean isBuyer = currentUser.getRole() == User.Role.BUYER;

        if (stateLabel.equals("Menunggu Konfirmasi")) {
            if (isSeller) {
                // Seller bisa Confirm atau Reject
                btnConfirm.setVisibility(View.VISIBLE);
                btnReject.setVisibility(View.VISIBLE);
            }
            // Buyer hanya menunggu (tidak ada tombol)
        }
        else if (stateLabel.equals("Siap COD")) {
            if (isBuyer) {
                // Buyer harus menunjukkan QR Code
                btnShowQr.setVisibility(View.VISIBLE);
            }
            if (isSeller) {
                // Seller harus scan QR Code milik Buyer
                btnScanQr.setVisibility(View.VISIBLE);
            }
        }
        // State Selesai/Ditolak/Batal -> Tidak ada tombol aksi
    }

    private void setupListeners() {
        // SELLER ACTIONS
        btnConfirm.setOnClickListener(v -> {
            try {
                // Delegasi ke State Object
                transaction.confirm();
                Toast.makeText(this, "Pesanan Dikonfirmasi!", Toast.LENGTH_SHORT).show();
                refreshUiState(); // Refresh UI
            } catch (Exception e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        btnReject.setOnClickListener(v -> {
            try {
                transaction.reject();
                Toast.makeText(this, "Pesanan Ditolak.", Toast.LENGTH_SHORT).show();
                refreshUiState();
            } catch (Exception e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        btnScanQr.setOnClickListener(v -> {
            // Simulasi Scan QR Berhasil
            try {
                transaction.scanQr();
                showSuccessDialog("Scan Berhasil!", "Dana telah diteruskan ke Saldo Anda.");
                refreshUiState();
            } catch (Exception e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        // BUYER ACTION
        btnShowQr.setOnClickListener(v -> {
            // Tampilkan Pop-up QR Code Dummy
            new AlertDialog.Builder(this)
                    .setTitle("QR Code COD")
                    .setMessage("Tunjukkan QR ini ke Penjual saat bertemu.")
                    .setIcon(android.R.drawable.ic_menu_camera) // Icon dummy
                    .setPositiveButton("Tutup", null)
                    .show();
        });
    }

    private void showSuccessDialog(String title, String msg) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(msg)
                .setPositiveButton("OK", null)
                .show();
    }
}