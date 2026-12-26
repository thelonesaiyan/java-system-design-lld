public class StaticEx {
    private static class BankAccount {
        private static int totalAccounts = 0;
        private long balance;

        BankAccount() {
            totalAccounts++;
        }

        static int getTotalAccounts() {
            return totalAccounts;
        }
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        BankAccount b = new BankAccount();
        System.out.println(b.getTotalAccounts());
        a = null;
        b = null;
        System.out.println(BankAccount.getTotalAccounts());
    }
}