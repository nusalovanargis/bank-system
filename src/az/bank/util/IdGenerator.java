package az.bank.util;

import java.util.Random;

public class IdGenerator {
    private static int customerCounter = 1;
    private static int transactionCounter = 1;
    private static final Random random = new Random();

    public static int nextCustomerId() {
        return customerCounter++;
    }

    public static int nextTransactionId() {
        return transactionCounter++;
    }

    public static String generateAccountNumber() {
        StringBuilder sb = new StringBuilder("AZ");
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
}
