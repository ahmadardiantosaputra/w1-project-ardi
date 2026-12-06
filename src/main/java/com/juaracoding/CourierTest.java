package com.juaracoding;

import java.util.Scanner;

public class CourierTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaKurir = "";
        String jenisLayanan = "";

        int tarifPerKg = 0;
        int biayaLayanan = 0;

        System.out.println("================================");
        System.out.println("       KURIR JASA EKSPEDISI");
        System.out.println("================================");

        // kurir list
        System.out.println("Pilih Kurir:");
        System.out.println("1. JNE");
        System.out.println("2. J&T");
        System.out.println("3. SiCepat");
        System.out.println("4. POS Indonesia");

        // SWITCH CASE untuk menentukan kurir
        while (true) {

            System.out.print("Masukkan pilihan nomor kurir: ");
            String pilihanKurir = input.nextLine().trim();

            switch (pilihanKurir) {
                case "1":
                    namaKurir = "JNE";
                    tarifPerKg = 10000;
                    break;

                case "2":
                    namaKurir = "J&T";
                    tarifPerKg = 9000;
                    break;

                case "3":
                    namaKurir = "SiCepat";
                    tarifPerKg = 8500;
                    break;

                case "4":
                    namaKurir = "POS Indonesia";
                    tarifPerKg = 8000;
                    break;

                default:
                    System.out.println("Pilihan nomor kurir tidak tersedia!");
                    continue;
            }

            break;
        }

        // Validasi pilihan kurir
        if (tarifPerKg != 0) {

            System.out.println("\nPilih Jenis Layanan:");
            System.out.println("1. Reguler");
            System.out.println("2. Express");

            // menentukan layanan
            while (true) {
                System.out.print("Masukkan pilihan layanan: ");

                String pilihanLayanan = input.nextLine().trim();

                switch (pilihanLayanan) {
                    case "1":
                        jenisLayanan = "Reguler";
                        biayaLayanan = 5000;
                        break;

                    case "2":
                        jenisLayanan = "Express";
                        biayaLayanan = 15000;
                        break;

                    default:
                        System.out.println("Pilihan layanan tidak tersedia!");
                        continue;
                }

                break;
            }

            // Validasi pilihan layanan
            if (!jenisLayanan.isEmpty()) {
                while (true) {

                    System.out.print("\nMasukkan berat paket (kg): ");
                    double berat = input.nextDouble();

                    if (berat > 0) {

                        int beratTagihan = (int) Math.ceil(berat);

                        int biayaOngkir = beratTagihan * tarifPerKg;
                        int biayaPenanganan = 0;

                        if (beratTagihan > 10) {

                            if (beratTagihan >= 20) {
                                biayaPenanganan = 10000;
                            } else {
                                biayaPenanganan = 5000;
                            }

                        }

                        int totalBiaya = biayaOngkir + biayaLayanan + biayaPenanganan;

                        System.out.println("\n================================");
                        System.out.println("       DETAIL PENGIRIMAN");
                        System.out.println("================================");

                        System.out.println("Nama Kurir       : " + namaKurir);
                        System.out.println("Jenis Layanan    : " + jenisLayanan);
                        System.out.println("Berat Paket      : " + berat + " kg");
                        System.out.println("Berat Tagihan    : " + beratTagihan + " kg");
                        System.out.println("Tarif per Kg     : Rp" + tarifPerKg);
                        System.out.println("Biaya Ongkir     : Rp" + biayaOngkir);
                        System.out.println("Biaya Layanan    : Rp" + biayaLayanan);
                        System.out.println("Biaya Penanganan : Rp" + biayaPenanganan);

                        System.out.println("--------------------------------");
                        System.out.println("TOTAL BIAYA      : Rp" + totalBiaya);
                        System.out.println("================================");

                    } else {
                        System.out.println("Berat paket harus lebih dari 0 kg!");
                        continue;
                    }
                    break;
                }
            }
        }

        input.close();
    }

}
