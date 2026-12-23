package az.bank.util;

import az.bank.model.Account;
import az.bank.model.Transaction;

import java.util.LinkedList;

public class ReceiptPrinter {
    private static final int WIDTH = 34;

    private static String border() {
        StringBuilder sb = new StringBuilder("+");
        for (int i = 0; i < WIDTH + 2; i++) {
            sb.append('-');
        }
        sb.append("+\n");
        return sb.toString();
    }

    private static String line(String text) {
        return String.format("| %-" + WIDTH + "s |\n", text);
    }

    private static String centered(String text) {
        int left = (WIDTH - text.length()) / 2;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < left; i++) {
            sb.append(' ');
        }
        sb.append(text);
        return line(sb.toString());
    }

    public static String printReceipt(Transaction t) {
        return buildReceipt(t, null);
    }

    public static String printReceipt(Transaction t, double newBalance) {
        return buildReceipt(t, newBalance);
    }

    private static String buildReceipt(Transaction t, Double newBalance) {
        StringBuilder sb = new StringBuilder();
        sb.append(border());
        sb.append(centered("BANK ÇEKİ"));
        sb.append(border());
        sb.append(line("Əməliyyat: " + t.getType()));
        sb.append(line("Çek №:     " + t.getId()));
        if (t.getFromAccount() != null) {
            sb.append(line("Hesab (-):  " + t.getFromAccount()));
        }
        if (t.getToAccount() != null) {
            sb.append(line("Hesab (+):  " + t.getToAccount()));
        }
        sb.append(line("Məbləğ:    " + String.format("%.2f", t.getAmount()) + " AZN"));
        if (t.getDescription() != null && !t.getDescription().isEmpty()) {
            sb.append(line(t.getDescription()));
        }
        if (newBalance != null) {
            sb.append(line("Yeni balans: " + String.format("%.2f", newBalance) + " AZN"));
        }
        sb.append(border());
        return sb.toString();
    }

    public static String printStatement(Account account, LinkedList<Transaction> history) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== HESAB ÇIXARIŞI ==========\n");
        sb.append("Hesab:   ").append(account.getAccountNumber()).append('\n');
        sb.append("Növ:     ").append(account.getType().getLabel()).append('\n');
        sb.append("Sahib:   ").append(account.getOwner().getFullName()).append('\n');
        sb.append("Balans:  ").append(String.format("%.2f", account.getBalance())).append(" AZN\n");
        sb.append("------------------------------------\n");
        if (history.isEmpty()) {
            sb.append("Əməliyyat yoxdur.\n");
        } else {
            sb.append(String.format("%-4s %-9s %12s  %s\n", "№", "Növ", "Məbləğ", "İzah"));
            for (Transaction t : history) {
                boolean incoming = account.getAccountNumber().equalsIgnoreCase(t.getToAccount());
                String sign = incoming ? "+" : "-";
                String amount = sign + String.format("%.2f", t.getAmount());
                String desc = t.getDescription() == null ? "" : t.getDescription();
                sb.append(String.format("%-4d %-9s %12s  %s\n",
                        t.getId(), t.getType(), amount, desc));
            }
        }
        sb.append("====================================\n");
        return sb.toString();
    }
}
