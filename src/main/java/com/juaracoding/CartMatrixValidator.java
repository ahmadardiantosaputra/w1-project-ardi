
package com.juaracoding;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class CartMatrixValidator {

        // Data barang: Nama, Harga, Stok, Kuantitas
        private static final Object[][] dataBarang = {
                        { "Laptop Asus SDET", 14_500_000L, true, 1 },
                        { "Mechanical Keyboard", 850_000L, true, 2 },
                        { "Mouse Wireless", 250_000L, true, 2 },
                        { "USB-C Hub", 350_000L, false, 1 },
                        { "Monitor 24 Inch", 2_100_000L, true, 1 }
        };

        private static final long maksimalDiskon = 1_500_000;

        // Format Rupiah
        private static String formatRupiah(BigDecimal nominal) {

                NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

                formatter.setMinimumFractionDigits(0);
                formatter.setMaximumFractionDigits(0);

                return formatter.format(nominal);
        }

        public static void main(String[] args) {

                long totalBelanja = 0;
                int indexBarangTermahal = -1;

                System.out.println("==============================================================");
                System.out.println("CART MATRIX VALIDATOR");
                System.out.println("==============================================================");

                System.out.printf("%-23s | %15s | %5s | %17s | %s%n",
                                "Nama Barang", "Harga Satuan", "Qty", "Subtotal", "Status");

                System.out.println("--------------------------------------------------------------");

                // Perulangan data barang
                for (int i = 0; i < dataBarang.length; i++) {

                        String nama = (String) dataBarang[i][0];
                        long harga = (long) dataBarang[i][1];
                        boolean stok = (boolean) dataBarang[i][2];
                        int jumlah = (int) dataBarang[i][3];

                        long subtotal = harga * jumlah;

                        // Validasi stok
                        if (!stok) {

                                System.out.printf("%-23s | %15s | %5d | %17s | %s%n", nama,
                                                formatRupiah(BigDecimal.valueOf(harga)), jumlah,
                                                formatRupiah(BigDecimal.valueOf(subtotal)), "STOK KOSONG");

                                System.out.println("WARNING: " + nama + " Stok Kosong!");

                                continue;
                        }

                        // Hitung total belanja
                        totalBelanja += subtotal;

                        // Cari barang paling mahal
                        if (indexBarangTermahal == -1
                                        || harga > (long) dataBarang[indexBarangTermahal][1]) {

                                indexBarangTermahal = i;
                        }

                        System.out.printf("%-23s | %15s | %5d | %17s | %s%n",
                                        nama,
                                        formatRupiah(BigDecimal.valueOf(harga)),
                                        jumlah,
                                        formatRupiah(BigDecimal.valueOf(subtotal)),
                                        "TERSEDIA");
                }

                System.out.println("--------------------------------------------------------------");

                // Menghitung diskon
                BigDecimal diskon = BigDecimal.ZERO;
                String voucher = "Tidak ada diskon";

                if (totalBelanja >= 10_000_000) {

                        BigDecimal diskon10 = BigDecimal.valueOf(totalBelanja)
                                        .multiply(new BigDecimal("0.10"));

                        diskon = diskon10.min(BigDecimal.valueOf(maksimalDiskon));

                        voucher = "10% (maksimal Rp1.500.000)";

                } else if (totalBelanja >= 5_000_000) {

                        diskon = BigDecimal.valueOf(totalBelanja)
                                        .multiply(new BigDecimal("0.05"));

                        voucher = "5%";
                }

                // Total pembayaran
                BigDecimal totalAkhir = BigDecimal.valueOf(totalBelanja).subtract(diskon);

                // Struk pembayaran
                System.out.println();
                System.out.println("================ RINCIAN PEMBAYARAN =================");

                System.out.println("Total Belanja Bersih : "
                                + formatRupiah(BigDecimal.valueOf(totalBelanja)));

                System.out.println("Voucher Digunakan    : " + voucher);

                System.out.println("Total Diskon         : " + formatRupiah(diskon));

                System.out.println("------------------------------------------------------");

                System.out.println("TOTAL BAYAR          : " + formatRupiah(totalAkhir));

                System.out.println("======================================================");

                // Barang paling mahal
                System.out.println();
                System.out.println("============= HASIL VALIDASI KERANJANG ===============");

                if (indexBarangTermahal != -1) {

                        System.out.println("Barang Paling Mahal  : "
                                        + dataBarang[indexBarangTermahal][0]);

                        System.out.println("Harga Satuan         : "
                                        + formatRupiah(BigDecimal.valueOf(
                                                        (long) dataBarang[indexBarangTermahal][1])));

                } else {

                        System.out.println("Tidak ada barang yang berhasil dibeli.");
                }

                System.out.println("Status Validasi      : SELESAI");
                System.out.println("======================================================");
        }
}
