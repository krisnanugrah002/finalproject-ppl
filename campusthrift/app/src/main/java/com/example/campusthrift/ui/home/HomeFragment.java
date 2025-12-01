package com.example.campusthrift.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.campusthrift.R;
import com.example.campusthrift.data.MockDataSource;
import com.example.campusthrift.model.User;
import com.example.campusthrift.ui.upload.AddProductActivity;

public class HomeFragment extends Fragment {

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        User currentUser = MockDataSource.getInstance().getCurrentUser();
        TextView tvWelcome = view.findViewById(R.id.tv_welcome);

        // Format string resource: "Hello, %1$s!"
        tvWelcome.setText(getString(R.string.welcome_text, currentUser.getName()));

        // Tombol JUAL
        view.findViewById(R.id.btn_menu_jual).setOnClickListener(v -> {
            // Buka halaman Add Product (Batch 5)
            Intent intent = new Intent(getActivity(), AddProductActivity.class);
            startActivity(intent);
        });

        // Tombol BELI
        view.findViewById(R.id.btn_menu_beli).setOnClickListener(v -> {
            Toast.makeText(getContext(), "Silakan cek Tab Transaksi atau Cari Barang", Toast.LENGTH_SHORT).show();
        });
    }
}