package com.example.campusthrift.ui.transaction;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campusthrift.R;
import com.example.campusthrift.data.MockDataSource;
import com.example.campusthrift.model.Transaction;
import com.example.campusthrift.model.User;

import java.util.List;

public class TransactionFragment extends Fragment {

    private RecyclerView recyclerView;
    private TransactionAdapter adapter;
    private MockDataSource dataSource;

    // Status filter saat ini
    private boolean isViewingSellerTab = false;

    public TransactionFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_transaction, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.rv_transactions);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        dataSource = MockDataSource.getInstance();

        Button btnBeli = view.findViewById(R.id.btn_filter_beli);
        Button btnJual = view.findViewById(R.id.btn_filter_jual);

        // Default: Tab Beli
        loadData(false);

        btnBeli.setOnClickListener(v -> {
            isViewingSellerTab = false; // Set mode Buyer
            loadData(false);
            btnBeli.setBackgroundColor(getResources().getColor(R.color.blue_light));
            btnJual.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
        });

        btnJual.setOnClickListener(v -> {
            isViewingSellerTab = true; // Set mode Seller
            loadData(true);
            btnJual.setBackgroundColor(getResources().getColor(R.color.blue_light));
            btnBeli.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresh data saat kembali dari detail activity
        loadData(isViewingSellerTab);
    }

    private void loadData(boolean isSellerMode) {
        User currentUser = dataSource.getCurrentUser();
        List<Transaction> data;

        if (isSellerMode) {
            // Ambil data penjualan
            data = dataSource.getTransactionsBySeller("u2"); // Hardcode seller u2 (Budi) utk demo
        } else {
            // Ambil data pembelian
            data = dataSource.getTransactionsByBuyer(currentUser.getId());
        }

        // PASSING 'isSellerMode' ke ADAPTER
        adapter = new TransactionAdapter(data, isSellerMode);
        recyclerView.setAdapter(adapter);
    }
}