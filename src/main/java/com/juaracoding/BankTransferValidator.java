package com.juaracoding;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BankTransferValidator {

        private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        private static final LocalTime RTGS_OPENING_TIME = LocalTime.of(8, 0, 0);
        private static final LocalTime RTGS_CUTOFF_TIME = LocalTime.of(15, 0, 0);

        private static final Pattern TRANSFER_PATTERN = Pattern.compile(
                        "TRX:\\s*(?<trxCode>FT\\d{8}-\\d{6})\\s*\\|\\s*" +
                                        "Waktu:\\s*(?<timestamp>\\d{4}-\\d{2}-\\d{2}\\s+\\d{2}:\\d{2}:\\d{2})\\s*\\|\\s*"
                                        +
                                        "Rek Asal:\\s*(?<sourceAccount>\\d+)\\s*\\((?<sourceName>[^)]+)\\)\\s*\\|\\s*" +
                                        "Bank Asal:\\s*(?<sourceBank>[A-Z][A-Z0-9 _]*?)\\s*\\|\\s*" +
                                        "Rek Tujuan:\\s*(?<destinationBank>[A-Z][A-Z0-9 _]*?)-(?<destinationAccount>\\d+)\\s*"
                                        +
                                        "\\((?<destinationName>[^)]+)\\)\\s*\\|\\s*" +
                                        "Nominal:\\s*(?<amount>Rp\\s*[\\d.]+,\\d{2})\\s*\\|\\s*" +
                                        "Tipe:\\s*(?<transferType>BI-FAST|REALTIME_ONLINE|RTGS|INTERNAL_TRANSFER)\\s*\\|\\s*"
                                        +
                                        "Channel:\\s*(?<channel>[A-Z_]+)\\s*\\|\\s*" +
                                        "Berita:\\s*(?<description>[^|]*)\\|\\s*" +
                                        "Ref Bank:\s*(?<bankReference>[A-Z0-9-]+)\s*",
                        Pattern.CASE_INSENSITIVE);

        private record TransferAudit(
                        String transactionCode,
                        LocalDateTime transactionDateTime,
                        String sourceAccount,
                        String sourceName,
                        String sourceBank,
                        String destinationBank,
                        String destinationAccount,
                        String destinationName,
                        double transferAmount,
                        String transferType,
                        String channel,
                        String description,
                        String bankReference,
                        double adminFeeRate,
                        double adminFeeCharged,
                        double totalDebit,
                        String clearingStatus) {
        }

        public static void main(String[] args) {
                String[] rawTransfers = {
                                """
                                                TRX: FT20261008-882190 | Waktu: 2026-10-08 09:15:30 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: BCA-8830192841 (Siti Rahma) |
                                                Nominal: Rp 2.500.000,00 | Tipe: BI-FAST |
                                                Channel: MOBILE_BANKING | Berita: Transfer pribadi |
                                                Ref Bank: BF20261008A19001
                                                """,

                                """
                                                TRX: FT20261008-882191 | Waktu: 2026-10-08 11:20:10 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: MANDIRI-1200098124 (Toko Komputer) |
                                                Nominal: Rp 14.750.000,00 | Tipe: REALTIME_ONLINE |
                                                Channel: INTERNET_BANKING | Berita: Pembayaran invoice INV-2026-1048 |
                                                Ref Bank: RTO20261008M21901
                                                """,

                                """
                                                TRX: FT20261008-882192 | Waktu: 2026-10-08 14:45:00 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: BRI-0209182391 (Andi Wijaya) |
                                                Nominal: Rp 500.000,00 | Tipe: BI-FAST |
                                                Channel: MOBILE_BANKING | Berita: Penggantian biaya perjalanan |
                                                Ref Bank: BF20261008B19201
                                                """,

                                """
                                                TRX: FT20261008-882193 | Waktu: 2026-10-08 20:10:45 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: BCA-9910293841 (Rina Amelia) |
                                                Nominal: Rp 50.000.000,00 | Tipe: RTGS |
                                                Channel: INTERNET_BANKING | Berita: Pembayaran pembelian kendaraan |
                                                Ref Bank: RTGS20261008N19301
                                                """,

                                """
                                                TRX: FT20261008-882194 | Waktu: 2026-10-08 10:31:22 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: BANK SYARIAH INDONESIA-712009182736 (PT Amanah Sentosa) |
                                                Nominal: Rp 1.250.000,00 | Tipe: BI-FAST |
                                                Channel: MOBILE_BANKING | Berita: Pembayaran pesanan PO-7781 |
                                                Ref Bank: -
                                                """,

                                """
                                                TRX: FT20261008-882195 | Waktu: 2026-10-08 13:05:17 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: CIMB_NIAGA-800123456789 (PT Sumber Makmur) |
                                                Nominal: Rp 8.750.000,00 | Tipe: REALTIME_ONLINE |
                                                Channel: INTERNET_BANKING | Berita: Pembayaran termin proyek tahap 1 |
                                                Ref Bank: RTO20261008C19501
                                                """,

                                """
                                                TRX: FT20261008-882196 | Waktu: 2026-10-08 14:59:59 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: BTN-009812345678 (CV Karya Nusantara) |
                                                Nominal: Rp 25.000.000,00 | Tipe: RTGS |
                                                Channel: INTERNET_BANKING | Berita: Pembayaran kontrak kerja |
                                                Ref Bank: RTGS20261008T19601
                                                """,

                                """
                                                TRX: FT20261008-882197 | Waktu: 2026-10-08 08:00:00 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: PERMATA-013456789012 (Lestari Putri) |
                                                Nominal: Rp 3.100.000,00 | Tipe: BI-FAST |
                                                Channel: MOBILE_BANKING | Berita: Pembayaran uang muka sewa |
                                                Ref Bank: BF20261008P19701
                                                """,

                                """
                                                TRX: FT20261009-882198 | Waktu: 2026-10-09 15:30:00 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: DANAMON-001234567890 (Agus Pratama) |
                                                Nominal: Rp 4.200.000,00 | Tipe: REALTIME_ONLINE |
                                                Channel: MOBILE_BANKING | Berita: Pembayaran jasa konsultasi |
                                                Ref Bank: RTO20261009D19801
                                                """,

                                """
                                                TRX: FT20261009-882199 | Waktu: 2026-10-09 07:59:59 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: MANDIRI-880012340001 (PT Logistik Utama) |
                                                Nominal: Rp 12.000.000,00 | Tipe: RTGS |
                                                Channel: INTERNET_BANKING | Berita: Pembayaran tagihan logistik |
                                                Ref Bank: RTGS20261009N19901
                                                """,

                                """
                                                TRX: FT20261009-882200 | Waktu: 2026-10-09 15:00:00 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: BCA-881122334455 (PT Digital Solusi) |
                                                Nominal: Rp 7.000.000,00 | Tipe: RTGS |
                                                Channel: INTERNET_BANKING | Berita: Pembayaran layanan tahunan |
                                                Ref Bank: RTGS20261009B20001
                                                """,

                                """
                                                TRX: FT20261009-882201 | Waktu: 2026-10-09 16:42:11 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: BRI-000987654321 (Dewi Anggraini) |
                                                Nominal: Rp 950.000,00 | Tipe: BI-FAST |
                                                Channel: MOBILE_BANKING | Berita: Transfer untuk kebutuhan keluarga |
                                                Ref Bank: -
                                                """,

                                """
                                                TRX: FT20261009-882202 | Waktu: 2026-10-09 10:22:03 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: BNI-2210091823 (Dimas Pratama) |
                                                Nominal: Rp 1.250.000,00 | Tipe: INTERNAL_TRANSFER |
                                                Channel: MOBILE_BANKING | Berita: Transfer ke rekening BNI |
                                                Ref Bank: BNI20261009I20201
                                                """,

                                """
                                                TRX: FT20261009-882203 | Waktu: 2026-10-09 11:40:15 |
                                                Rek Asal: 5210984122 (Budi Santoso) | Bank Asal: BNI |
                                                Rek Tujuan: BNI-7710293841 (PT Mitra Niaga) |
                                                Nominal: Rp 9.500.000,00 | Tipe: INTERNAL_TRANSFER |
                                                Channel: INTERNET_BANKING | Berita: Pembayaran antar rekening BNI |
                                                Ref Bank: BNI20261009I20301
                                                """
                };

                List<TransferAudit> audits = new ArrayList<>();
                List<String> parsingErrors = new ArrayList<>();

                for (int i = 0; i < rawTransfers.length; i++) {
                        try {
                                audits.add(parseTransfer(rawTransfers[i]));
                        } catch (RuntimeException exception) {
                                parsingErrors.add("Payload ke-" + (i + 1) + ": " + exception.getMessage());
                        }
                }

                printAuditReport(audits, parsingErrors, rawTransfers.length);
        }

        private static TransferAudit parseTransfer(String rawTransfer) {
                Matcher matcher = TRANSFER_PATTERN.matcher(rawTransfer.trim());

                if (!matcher.matches()) {
                        throw new IllegalArgumentException("Format payload tidak sesuai pola transfer.");
                }

                String transactionCode = matcher.group("trxCode").trim();
                String timestampText = normalizeWhitespace(matcher.group("timestamp"));
                LocalDateTime transactionDateTime = LocalDateTime.parse(
                                timestampText,
                                TIMESTAMP_FORMATTER);

                String sourceAccount = matcher.group("sourceAccount").trim();
                String sourceName = normalizeWhitespace(matcher.group("sourceName"));
                String sourceBank = normalizeBankName(matcher.group("sourceBank"));
                String destinationBank = normalizeWhitespace(
                                matcher.group("destinationBank").replace('_', ' ')).toUpperCase(Locale.ROOT);
                String destinationAccount = matcher.group("destinationAccount").trim();
                String destinationName = normalizeWhitespace(matcher.group("destinationName"));
                double transferAmount = parseRupiah(matcher.group("amount"));
                String transferType = matcher.group("transferType").toUpperCase(Locale.ROOT);
                String channel = matcher.group("channel").toUpperCase(Locale.ROOT);
                String description = normalizeWhitespace(matcher.group("description"));
                String bankReference = matcher.group("bankReference").trim();

                double adminFeeRate = calculateAdminFee(
                                sourceBank,
                                destinationBank,
                                transferType);
                // Karena field status dihilangkan, seluruh payload yang valid dihitung sebagai
                // transaksi.
                double adminFeeCharged = adminFeeRate;
                double totalDebit = transferAmount + adminFeeCharged;

                String clearingStatus = determineClearingStatus(
                                transferType,
                                transactionDateTime);

                return new TransferAudit(
                                transactionCode,
                                transactionDateTime,
                                sourceAccount,
                                sourceName,
                                sourceBank,
                                destinationBank,
                                destinationAccount,
                                destinationName,
                                transferAmount,
                                transferType,
                                channel,
                                description,
                                bankReference,
                                adminFeeRate,
                                adminFeeCharged,
                                totalDebit,
                                clearingStatus);
        }

        private static double parseRupiah(String rawAmount) {
                String normalizedAmount = rawAmount
                                .replaceAll("(?i)Rp", "")
                                .replace(".", "")
                                .replace(",", ".")
                                .replaceAll("\\s+", "")
                                .trim();

                return Double.parseDouble(normalizedAmount);
        }

        private static double calculateAdminFee(
                        String sourceBank,
                        String destinationBank,
                        String transferType) {
                // transfer ke bank yang sama bebas biaya admin.
                if (sourceBank.equalsIgnoreCase(destinationBank)) {
                        return 0.0;
                }

                // INTERNAL_TRANSFER hanya valid untuk bank asal dan tujuan yang sama.
                return switch (transferType) {
                        case "BI-FAST" -> 2_500.00;
                        case "REALTIME_ONLINE" -> 6_500.00;
                        case "RTGS" -> 30_000.00;
                        case "INTERNAL_TRANSFER" -> throw new IllegalArgumentException(
                                        "INTERNAL_TRANSFER harus menggunakan bank tujuan yang sama.");
                        default -> throw new IllegalArgumentException(
                                        "Tipe transfer tidak dikenal: " + transferType);
                };
        }

        private static String normalizeBankName(String value) {
                return normalizeWhitespace(value)
                                .replace('_', ' ')
                                .toUpperCase(Locale.ROOT);
        }

        private static String determineClearingStatus(
                        String transferType,
                        LocalDateTime transactionDateTime) {
                if (!"RTGS".equals(transferType)) {
                        return "-";
                }

                LocalTime transactionTime = transactionDateTime.toLocalTime();
                boolean withinOperatingHours = !transactionTime.isBefore(RTGS_OPENING_TIME)
                                && !transactionTime.isAfter(RTGS_CUTOFF_TIME);

                return withinOperatingHours ? "[SAME_DAY_SETTLED]" : "[PENDING_NEXT_DAY_SETTLEMENT]";
        }

        private static String normalizeWhitespace(String value) {
                return value == null ? "" : value.trim().replaceAll("\\s+", " ");
        }

        private static void printAuditReport(
                        List<TransferAudit> audits,
                        List<String> parsingErrors,
                        int totalPayloads) {
                double totalTransfer = 0.0;
                double totalAdminFeeCharged = 0.0;
                double grandTotalDebit = 0.0;
                int nextDaySettlementCount = 0;
                int sameBankTransferCount = 0;

                StringBuilder report = new StringBuilder();
                String line = "-".repeat(195);
                String rowFormat = "%-18s | %-16s | %-40s | %-16s | %15s | %-27s | %15s | %-30s%n";

                report.append("\nBANK TRANSFER QA AUDIT REPORT\n");
                report.append("Rekening sumber: BNI - 5210984122 (Budi Santoso)\n");
                report.append("Jumlah payload diterima: ").append(totalPayloads)
                                .append(" | Berhasil diparsing: ").append(audits.size())
                                .append(" | Gagal diparsing: ").append(parsingErrors.size()).append("\n");
                report.append(line).append('\n');
                report.append(String.format(rowFormat,
                                "KODE TRX", "TANGGAL/WAKTU", "BANK / PENERIMA", "TIPE TRANSFER",
                                "NOMINAL", "ADMIN (TARIF / DIBEBANKAN)", "TOTAL DEBIT", "STATUS KLIRING"));
                report.append(line).append('\n');

                for (TransferAudit audit : audits) {
                        if (audit.sourceBank().equalsIgnoreCase(audit.destinationBank())) {
                                sameBankTransferCount++;
                        }

                        String recipient = truncate(
                                        audit.destinationBank() + " / " + audit.destinationName(), 40);
                        String adminFeeLabel = formatRupiah(audit.adminFeeRate())
                                        + " / " + formatRupiah(audit.adminFeeCharged());

                        report.append(String.format(
                                        rowFormat,
                                        audit.transactionCode(),
                                        audit.transactionDateTime().format(TIMESTAMP_FORMATTER),
                                        recipient,
                                        audit.transferType(),
                                        formatRupiah(audit.transferAmount()),
                                        adminFeeLabel,
                                        formatRupiah(audit.totalDebit()),
                                        audit.clearingStatus()));

                        // Semua payload valid dihitung karena tidak ada field status transaksi.
                        totalTransfer += audit.transferAmount();
                        totalAdminFeeCharged += audit.adminFeeCharged();
                        grandTotalDebit += audit.totalDebit();

                        if ("[PENDING_NEXT_DAY_SETTLEMENT]".equals(audit.clearingStatus())) {
                                nextDaySettlementCount++;
                        }
                }

                report.append(line).append('\n');
                report.append("RINGKASAN VALIDASI TRANSFER\n");
                report.append(String.format("RTGS menunggu settlement : %d%n", nextDaySettlementCount));
                report.append(String.format("Transfer sesama bank     : %d (bebas biaya admin)%n",
                                sameBankTransferCount));

                report.append("\nREKAPITULASI DEBIT\n");
                report.append(String.format("Total Transfer Bersih            : %s%n",
                                formatRupiah(totalTransfer)));
                report.append(String.format("Total Biaya Admin Perbankan       : %s%n",
                                formatRupiah(totalAdminFeeCharged)));
                report.append(String.format("Grand Total Debit Nasabah        : %s%n",
                                formatRupiah(grandTotalDebit)));
                report.append(line).append('\n');

                if (!parsingErrors.isEmpty()) {
                        report.append("DETAIL PAYLOAD YANG GAGAL DIPARSING\n");
                        for (String error : parsingErrors) {
                                report.append("- ").append(error).append('\n');
                        }
                        report.append(line).append('\n');
                }

                System.out.print(report);
        }

        private static String truncate(String value, int maxLength) {
                if (value.length() <= maxLength) {
                        return value;
                }
                return value.substring(0, maxLength - 3) + "...";
        }

        private static String formatRupiah(double amount) {
                NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
                formatter.setMinimumFractionDigits(2);
                formatter.setMaximumFractionDigits(2);
                return formatter.format(amount);
        }
}
