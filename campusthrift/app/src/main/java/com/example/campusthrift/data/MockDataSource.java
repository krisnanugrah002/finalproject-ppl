package com.example.campusthrift.data;

import com.example.campusthrift.model.Product;
import com.example.campusthrift.model.Transaction;
import com.example.campusthrift.model.User;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Singleton Mock Data.
 * Menggunakan package com.example.campusthrift yang BENAR.
 */
public class MockDataSource {
    private static MockDataSource instance;

    private List<User> users = new ArrayList<>();
    private List<Product> products = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();

    private User currentUser;

    private MockDataSource() {
        initData();
    }

    public static synchronized MockDataSource getInstance() {
        if (instance == null) {
            instance = new MockDataSource();
        }
        return instance;
    }

    private void initData() {
        // 1. Init Users
        User krisna = new User("u1", "Krisna", "08123456789", User.Role.BUYER);
        User sellerBudi = new User("u2", "Budi Thrift", "08987654321", User.Role.SELLER);

        users.add(krisna);
        users.add(sellerBudi);

        this.currentUser = krisna; // Default login sebagai Krisna

        // 2. Init Products
        // Menggunakan icon bawaan android (ic_menu_gallery) agar tidak error resource missing
        int placeholderImg = android.R.drawable.ic_menu_gallery;

        Product p1 = new Product("p1", "Kemeja Uniqlo Bekas", "Baru dipakai 2 kali, kondisi 98%",
                150000, 1, sellerBudi.getId(), placeholderImg);

        Product p2 = new Product("p2", "Sepatu Converse High", "Original, size 42, minus box",
                250000, 1, sellerBudi.getId(), placeholderImg);

        products.add(p1);
        products.add(p2);

        // 3. Init Transactions (Dummy History)
        // Transaksi 1: Pending (Menunggu Konfirmasi)
        Transaction t1 = new Transaction("t1", p1, krisna, sellerBudi, new Date());
        t1.setStatusLabel("Pending");

        // Transaksi 2: Ready To Meet (Siap COD Besok)
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 1);
        cal.set(Calendar.HOUR_OF_DAY, 14);

        Transaction t2 = new Transaction("t2", p2, krisna, sellerBudi, new Date());
        t2.setStatusLabel("ReadyToMeet");
        t2.setCodSchedule(cal.getTime());
        t2.setLocation("Kantin Pusat ITS");

        transactions.add(t1);
        transactions.add(t2);
    }

    // --- Methods ---
    public User getCurrentUser() { return currentUser; }

    public void setCurrentUserRole(User.Role role) {
        if (currentUser != null) currentUser.setRole(role);
    }

    public List<Product> getAllProducts() { return products; }

    public void addProduct(Product p) { products.add(p); }

    public List<Transaction> getTransactionsByBuyer(String buyerId) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getBuyer().getId().equals(buyerId)) result.add(t);
        }
        return result;
    }

    public List<Transaction> getTransactionsBySeller(String sellerId) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getSeller().getId().equals(sellerId)) result.add(t);
        }
        return result;
    }

    public Transaction getTransactionById(String id) {
        for (Transaction t : transactions) {
            if (t.getId().equals(id)) return t;
        }
        return null;
    }
}