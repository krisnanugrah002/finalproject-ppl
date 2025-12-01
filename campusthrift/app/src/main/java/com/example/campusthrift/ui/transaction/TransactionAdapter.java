package com.example.campusthrift.ui.transaction;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campusthrift.R;
import com.example.campusthrift.model.Transaction;
import com.example.campusthrift.utils.CurrencyUtils;
import com.example.campusthrift.ui.detail.TransactionDetailActivity;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

    private List<Transaction> transactionList;
    private Context context;
    private boolean isSellerTab; // Penanda kita sedang di tab mana

    public TransactionAdapter(List<Transaction> transactionList, boolean isSellerTab) {
        this.transactionList = transactionList;
        this.isSellerTab = isSellerTab;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_transaction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transaction transaction = transactionList.get(position);
        String status = transaction.getStatusLabel();

        // 1. Set Data Dasar
        holder.tvProductName.setText(transaction.getProduct().getName());
        holder.tvPrice.setText(CurrencyUtils.toRupiah(transaction.getProduct().getPrice()));
        holder.tvStatusBadge.setText(status);
        holder.tvDate.setText("Order ID: " + transaction.getId());

        // Label Tab
        holder.tvTypeLabel.setText(isSellerTab ? "Penjualan" : "Pembelian");

        // 2. RESET TAMPILAN (Penting karena RecyclerView me-recycle view lama)
        holder.btnConfirm.setVisibility(View.GONE);
        holder.btnReject.setVisibility(View.GONE);
        holder.btnScan.setVisibility(View.GONE);
        holder.btnShowQr.setVisibility(View.GONE);
        holder.cardRoot.setCardBackgroundColor(Color.WHITE); // Reset warna background
        holder.tvStatusBadge.setBackgroundColor(context.getResources().getColor(R.color.blue_primary));

        // 3. LOGIKA DINAMIS (State & Role)

        if (isSellerTab) {
            // --- TAB JUAL (Seller View) ---

            if (status.equals("Pending") || status.equals("Menunggu Konfirmasi")) {
                // Tampilkan Tombol Terima & Tolak
                holder.btnConfirm.setVisibility(View.VISIBLE);
                holder.btnReject.setVisibility(View.VISIBLE);
                holder.tvStatusBadge.setBackgroundColor(context.getResources().getColor(R.color.yellow_accent));
            }
            else if (status.equals("Siap COD")) {
                // Tampilkan Tombol Scan QR
                holder.btnScan.setVisibility(View.VISIBLE);
            }

        } else {
            // --- TAB BELI (Buyer View) ---

            if (status.equals("Siap COD")) {
                // Tampilkan Tombol Lihat QR
                holder.btnShowQr.setVisibility(View.VISIBLE);
            }
            else if (status.equals("Ditolak")) {
                // Ubah Warna Card jadi Merah Muda (biar teks tetap terbaca)
                holder.cardRoot.setCardBackgroundColor(Color.parseColor("#FFEBEE"));
                holder.tvStatusBadge.setBackgroundColor(context.getResources().getColor(R.color.red_error));
            }
        }

        // 4. HANDLING CLICK LISTENERS (Quick Actions)

        // Klik Detail (Klik area kartu selain tombol)
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, TransactionDetailActivity.class);
            intent.putExtra("TRANSACTION_DATA", transaction);
            context.startActivity(intent);
        });

        // Action: TERIMA
        holder.btnConfirm.setOnClickListener(v -> {
            transaction.confirm();
            Toast.makeText(context, "Pesanan Diterima", Toast.LENGTH_SHORT).show();
            notifyDataSetChanged(); // Refresh UI langsung
        });

        // Action: TOLAK
        holder.btnReject.setOnClickListener(v -> {
            transaction.reject();
            Toast.makeText(context, "Pesanan Ditolak", Toast.LENGTH_SHORT).show();
            notifyDataSetChanged();
        });

        // Action: SCAN QR (Simulasi)
        holder.btnScan.setOnClickListener(v -> {
            transaction.scanQr();
            new AlertDialog.Builder(context)
                    .setTitle("Scan Berhasil")
                    .setMessage("Dana diteruskan ke saldo Anda.")
                    .setPositiveButton("OK", null)
                    .show();
            notifyDataSetChanged();
        });

        // Action: LIHAT QR
        holder.btnShowQr.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("QR Code Saya")
                    .setMessage("Tunjukkan ke Penjual.")
                    .setIcon(android.R.drawable.ic_menu_camera)
                    .setPositiveButton("Tutup", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvPrice, tvStatusBadge, tvDate, tvTypeLabel;
        Button btnConfirm, btnReject, btnScan, btnShowQr;
        MaterialCardView cardRoot;
        ImageView imgProduct;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tv_product_name);
            tvPrice = itemView.findViewById(R.id.tv_price);
            tvStatusBadge = itemView.findViewById(R.id.tv_status_badge);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvTypeLabel = itemView.findViewById(R.id.tv_type_label);
            imgProduct = itemView.findViewById(R.id.img_product);

            // Buttons
            btnConfirm = itemView.findViewById(R.id.btn_card_confirm);
            btnReject = itemView.findViewById(R.id.btn_card_reject);
            btnScan = itemView.findViewById(R.id.btn_card_scan);
            btnShowQr = itemView.findViewById(R.id.btn_card_show_qr);
            cardRoot = itemView.findViewById(R.id.card_root);
        }
    }
}