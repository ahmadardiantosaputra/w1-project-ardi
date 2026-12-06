package com.juaracoding;

import java.util.Locale;
import java.util.Scanner;

public class ScholarshipEvaluatorTest {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=================================================");
        System.out.println("JUARACODING - SCHOLARSHIP QUALIFICATION ENGINE");
        System.out.println("Bootcamp SQA Automation 2026");
        System.out.println("=================================================");

        // =========================================
        // 1. INPUT DATA PENDAFTAR
        // =========================================

        System.out.print("ID Pendaftar : ");
        String applicantId = input.nextLine();

        System.out.print("Nama Lengkap : ");
        String applicantName = input.nextLine();

        // Input dan validasi jenjang pendidikan
        String educationLevel;

        while (true) {
            System.out.print("Pendidikan Terakhir (SMK/D3/S1/S2): ");
            educationLevel = input.nextLine()
                    .trim()
                    .toUpperCase(Locale.ROOT);

            if (educationLevel.equals("SMK") || educationLevel.equals("D3") || educationLevel.equals("S1")
                    || educationLevel.equals("S2")) {
                break;
            }

            System.out.println("Jenjang pendidikan tidak valid!");
        }

        // Input skor logika
        double logicScore;

        while (true) {
            System.out.print("Skor Tes Logika (0-100): ");

            try {
                logicScore = Double.parseDouble(input.nextLine().trim().replace(',', '.'));

                if (logicScore >= 0 && logicScore <= 100) {
                    break;
                }

                System.out.println("Skor harus berada pada rentang 0-100!");

            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }

        // Input skor coding
        double codingScore;

        while (true) {
            System.out.print("Skor Tes Coding (0-100): ");

            try {
                codingScore = Double.parseDouble(
                        input.nextLine().trim().replace(',', '.'));

                if (codingScore >= 0 && codingScore <= 100) {
                    break;
                }

                System.out.println("Skor harus berada pada rentang 0-100!");

            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }

        // Input kelengkapan dokumen
        boolean hasCompletedDocuments;

        while (true) {
            System.out.print("Dokumen Lengkap (ya/tidak): ");

            String documentInput = input.nextLine().trim().toLowerCase(Locale.ROOT);

            if (documentInput.equals("ya")) {
                hasCompletedDocuments = true;
                break;

            } else if (documentInput.equals("tidak")) {
                hasCompletedDocuments = false;
                break;

            } else {
                System.out.println("Input hanya boleh true atau false!");
            }
        }

        // Input pengalaman kerja
        int yearsOfExperience;

        while (true) {
            System.out.print("Pengalaman Kerja (Tahun): ");

            try {
                yearsOfExperience = Integer.parseInt(
                        input.nextLine().trim());

                if (yearsOfExperience >= 0) {
                    break;
                }

                System.out.println("Pengalaman kerja tidak boleh negatif!");

            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat!");
            }
        }

        // =========================================
        // 2. PERHITUNGAN SKOR RATA-RATA
        // =========================================

        double finalScore = (logicScore * 0.40) + (codingScore * 0.60);

        // =========================================
        // 3. PENENTUAN GRADE
        // =========================================

        String grade;

        if (finalScore >= 85.0) {
            grade = "A (EXCELLENT)";

        } else if (finalScore >= 75.0) {
            grade = "B (GOOD)";

        } else if (finalScore >= 65.0) {
            grade = "C (SATISFACTORY)";

        } else {
            grade = "D (UNQUALIFIED)";
        }

        // =========================================
        // 4. PENENTUAN BEASISWA
        // =========================================

        String scholarshipStatus;
        boolean qualified = false;

        // Kondisi pertama: dokumen administrasi
        if (!hasCompletedDocuments) {

            scholarshipStatus = "REJECTED (Dokumen Administrasi Tidak Lengkap)";

        } else {

            // evaluasi skor akhir
            if (finalScore >= 85.0) {

                scholarshipStatus = "FULL SCHOLARSHIP 100% (Beasiswa Penuh Bebas Biaya)";

                qualified = true;

            } else if (finalScore >= 75.0) {

                // evaluasi pengalaman kerja
                if (yearsOfExperience == 0) {

                    scholarshipStatus = "PARTIAL SCHOLARSHIP 50%";

                } else if (yearsOfExperience == 1) {

                    scholarshipStatus = "PARTIAL SCHOLARSHIP 75%";

                } else {

                    scholarshipStatus = "PARTIAL SCHOLARSHIP 75%";
                }

                qualified = true;

            } else {

                scholarshipStatus = "REGULAR ADMISSION (Tidak Mendapatkan Beasiswa)";
            }
        }

        // =========================================
        // 5. STATUS PENGUJIAN
        // =========================================

        String testingStatus;

        if (qualified) {
            testingStatus = "PASS [QUALIFIED]";

        } else if (!hasCompletedDocuments) {
            testingStatus = "PASS [REJECTED]";

        } else {
            testingStatus = "PASS [NOT QUALIFIED]";
        }

        // =========================================
        // 6. OUTPUT HASIL EVALUASI
        // =========================================

        System.out.println("\n=================================================");
        System.out.println("JUARACODING - SCHOLARSHIP QUALIFICATION ENGINE");
        System.out.println("Bootcamp SQA Automation 2026");
        System.out.println("=================================================");

        System.out.println("ID Pendaftar       : " + applicantId);
        System.out.println("Nama Lengkap       : " + applicantName);
        System.out.println("Pendidikan Terakhir: " + educationLevel);

        if (yearsOfExperience == 0) {
            System.out.println("Pengalaman Kerja  :  Fresh Graduate");
        } else {
            System.out.println("Pengalaman Kerja   : " + yearsOfExperience + " Tahun");
        }

        if (hasCompletedDocuments) {
            System.out.println("Dokumen Lengkap    : Lengkap (TRUE)");
        } else {
            System.out.println("Dokumen Lengkap    : Tidak Lengkap (FALSE)");
        }

        System.out.println("-------------------------------------------------");

        System.out.printf(Locale.US, "Skor Tes Logika    : %.2f (Bobot 40%%)%n", logicScore);

        System.out.printf(Locale.US, "Skor Tes Coding    : %.2f (Bobot 60%%)%n", codingScore);

        System.out.printf(Locale.US, "SKOR RATA-RATA     : %.2f%n", finalScore);

        System.out.println("GRADE PENCAPAIAN   : " + grade);

        System.out.println("-------------------------------------------------");

        System.out.println("HASIL KELAYAKAN    : " + scholarshipStatus);
        System.out.println("STATUS PENGUJIAN   : " + testingStatus);

        System.out.println("=================================================");

        input.close();

    }
}
