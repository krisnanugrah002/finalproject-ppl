package com.example.campusthrift.utils;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyUtils {

    public static String toRupiah(double amount) {
        Locale localeID = new Locale("in", "ID");
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localeID);
        formatRupiah.setMaximumFractionDigits(0);
        return formatRupiah.format(amount);
    }
}