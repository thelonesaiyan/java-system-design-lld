public class Pool {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("A");
        BankAccount b = new BankAccount("A");

        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a.hashCode() == b.hashCode());
    }
}