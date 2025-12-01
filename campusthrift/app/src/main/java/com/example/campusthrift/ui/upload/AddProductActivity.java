package com.example.campusthrift.ui.upload;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.campusthrift.R;
import com.example.campusthrift.data.MockDataSource;
import com.example.campusthrift.model.Product;
import com.example.campusthrift.model.User;
import com.example.campusthrift.pattern.chain.ProductValidator;
import com.google.android.material.textfield.TextInputEditText;

import java.util.UUID;

public class AddProductActivity extends AppCompatActivity {

    private TextInputEditText etName, etDesc, etPrice;
    private Button btnSubmit;
    private ProductValidator validator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        // Init Components
        etName = findViewById(R.id.et_product_name);
        etDesc = findViewById(R.id.et_product_desc);
        etPrice = findViewById(R.id.et_product_price);
        btnSubmit = findViewById(R.id.btn_submit_product);

        // Init Validator (Chain of Responsibility)
        validator = new ProductValidator();

        btnSubmit.setOnClickListener(v -> processUpload());
    }

    private void processUpload() {
        String name = etName.getText().toString();
        String desc = etDesc.getText().toString();
        String priceStr = etPrice.getText().toString();

        if (name.isEmpty() || desc.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Mohon lengkapi data", Toast.LENGTH_SHORT).show();
            return;
        }

        double price = Double.parseDouble(priceStr);
        User currentUser = MockDataSource.getInstance().getCurrentUser();

        // Buat Object Product Baru
        Product newProduct = new Product(
                UUID.randomUUID().toString(), // Random ID
                name,
                desc,
                price,
                1, // Default stock 1
                currentUser.getId(),
                android.R.drawable.ic_menu_gallery // Placeholder image
        );

        // JALANKAN CHAIN OF RESPONSIBILITY
        // Product akan diperiksa oleh IllegalItemHandler, dll.
        validator.validate(newProduct);

        // Cek Hasil Validasi
        if (newProduct.getStatus() == Product.ProductStatus.PUBLISHED) {
            // Lolos Filter -> Simpan ke Mock Data
            MockDataSource.getInstance().addProduct(newProduct);

            new AlertDialog.Builder(this)
                    .setTitle("Berhasil!")
                    .setMessage("Produk Anda berhasil ditayangkan.")
                    .setPositiveButton("OK", (d, w) -> finish())
                    .show();

        } else if (newProduct.getStatus() == Product.ProductStatus.UNDER_REVIEW) {
            // Kena Filter -> Beri Peringatan
            new AlertDialog.Builder(this)
                    .setTitle("Under Review")
                    .setMessage("Produk mengandung kata yang dilarang/mencurigakan. Tim kami akan meninjaunya.")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("Mengerti", (d, w) -> finish())
                    .show();
        }
    }
}