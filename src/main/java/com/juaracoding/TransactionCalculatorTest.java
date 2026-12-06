package com.juaracoding;

import java.util.Scanner;

public class TransactionCalculatorTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("=================================================");
        System.out.println(" FASTBANK DIGITAL - TEST DATA SETUP ENGINE ");
        System.out.println(" JuaraCoding SQA Bootcamp 2026 ");
        System.out.println("=================================================");
        // 1. Input Data Pengujian
        System.out.print("1. Masukkan Test Case ID (misal: TC-TRF-001) : ");
        String testCaseId = scanner.nextLine();
        System.out.print("2. Masukkan Saldo Awal Nasabah (IDR) : ");
        double initialBalance = scanner.nextDouble();
        System.out.print("3. Masukkan Nominal Transfer (IDR) : ");
        double transferAmount = scanner.nextDouble();
        System.out.print("4. Masukkan Persentase Biaya Admin (%) : ");
        double adminFeePercent = scanner.nextDouble();
        // 2. Kalkulasi Matematika
        double adminFeeAmount = transferAmount * (adminFeePercent / 100.0);
        double totalDeduction = transferAmount + adminFeeAmount;
        double remainingBalance = initialBalance - totalDeduction;
        boolean isTransferAllowed = remainingBalance > 0;

        // 3. Tampilkan Laporan Hasil Evaluasi
        System.out.println("\n=================================================");
        System.out.println(" HASIL EVALUASI DATA TRANSAKSI ");
        System.out.println("=================================================");
        System.out.println("Kasus Uji : " + testCaseId);
        System.out.println("Saldo Awal : Rp " + String.format("%,2f", initialBalance));
        System.out.println("Nominal Transfer : Rp " + String.format("%.2f", transferAmount));
        System.out.println("Biaya Admin (" + adminFeePercent + "%) : Rp " + String.format("%,.2f", adminFeeAmount));
        System.out.println("Total Pemotongan : Rp " + String.format("%,.2f", totalDeduction));
        System.out.println("Sisa Saldo Akhir : Rp " + String.format("%,.2f", remainingBalance));
        System.out.println(
                "Status Transaksi : " + (isTransferAllowed ? "ALLOWED[PASS]" : "INSUFFICIENT_FUNDS [BLOCKED]"));
        System.out.println("=================================================");
        scanner.close();
    }

}
