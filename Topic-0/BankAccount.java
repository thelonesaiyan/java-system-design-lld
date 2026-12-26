public class BankAccount {
    private static int totalAccounts = 0;
    private String accountNumber;

    BankAccount(String accountNumber) {
        totalAccounts++;
        this.accountNumber = accountNumber;
    }

    static int getTotalAccounts() {
        return totalAccounts;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof BankAccount obj)) return false;
        return this.accountNumber.equals(obj.accountNumber);
    }

    @Override
    public int hashCode() {
        return accountNumber.hashCode();
    }
}