
package com.juaracoding;

import java.util.Scanner;

public class FintechLoanCalculatorTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================================");
        System.out.println(" FastDana Digital - TEST DATA ");
        System.out.println(" JuaraCoding SQA Bootcamp 2026 ");
        System.out.println("=================================================");

        // Input data
        System.out.print("1. Masukkan ID Pengajuan (Contoh: LOAN-2026-001): ");
        String loanApplicationId = scanner.nextLine();

        System.out.print("2. Masukkan Nama Lengkap Nasabah: ");
        String borrowerName = scanner.nextLine();

        System.out.print("3. Pokok Pinjaman yang diajukan: Rp ");
        double principalAmount = scanner.nextDouble();

        System.out.print("4. Jangka waktu pinjaman dalam bulan: ");
        int tenorMonths = scanner.nextInt();

        System.out.print("5. Bunga tahunan dalam persen: ");
        double annualInterestRate = scanner.nextDouble();

        System.out.print("6. Biaya provisi administrasi awal (%): ");
        double provisionFeePercent = scanner.nextDouble();

        // Calculation
        double provisionFeeAmount = principalAmount * (provisionFeePercent / 100.0);

        double netFundsReceived = principalAmount - provisionFeeAmount;

        double totalInterest = principalAmount * (annualInterestRate / 100.0) * (tenorMonths / 12.0);

        double totalRepayment = principalAmount + totalInterest;

        double monthlyInstallment = totalRepayment / tenorMonths;

        // validasi
        boolean isEligible = principalAmount >= 1000000 && principalAmount <= 50000000;

        // Output
        System.out.println("\n=================================================");
        System.out.println("FAST_DANA DIGITAL - QA LOAN DATA SIMULATOR");
        System.out.println("JuaraCoding Bootcamp SQA 2026");
        System.out.println("=================================================");

        System.out.println("ID Pengajuan : " + loanApplicationId);
        System.out.println("Nama Nasabah : " + borrowerName);

        System.out.printf("Pokok Pinjaman : Rp %,.2f%n", principalAmount);

        System.out.println("Tenor : " + tenorMonths + " Bulan");

        System.out.printf("Biaya Provisi (%.1f%%): Rp %,.2f%n", provisionFeePercent, provisionFeeAmount);

        System.out.printf("Dana Diterima Cair : Rp %,.2f%n", netFundsReceived);

        System.out.println("-------------------------------------------------");

        System.out.printf("Total Bunga (%.1f%%): Rp %,.2f%n", annualInterestRate, totalInterest);

        System.out.printf("Total Pengembalian : Rp %,.2f%n", totalRepayment);

        System.out.printf("Cicilan per Bulan : Rp %,.2f / bulan%n", monthlyInstallment);

        System.out.println("-------------------------------------------------");

        System.out.println("Status Approval : " + (isEligible ? "ELIGIBLE [PASS]" : "NOT ELIGIBLE [FAIL]"));

        System.out.println("=================================================");

        scanner.close();
    }
}
