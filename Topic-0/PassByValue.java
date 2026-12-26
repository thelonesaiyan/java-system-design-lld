public class PassByValue {
    private static void swap(StringBuilder a, StringBuilder b) {
        System.out.println(System.identityHashCode(a) + ", " + System.identityHashCode(b));
        StringBuilder temp = a;
        System.out.println(System.identityHashCode(temp));
        a = b;
        b = temp;
        System.out.println(System.identityHashCode(a) + ", " + System.identityHashCode(b));
    }

    private static void tricky(StringBuilder a, StringBuilder b) {
        System.out.println(System.identityHashCode(a) + ", " + System.identityHashCode(b));
        a.append("1");
        a = b;
        a.append("2");
        System.out.println(System.identityHashCode(a) + ", " + System.identityHashCode(b));
    }

    public static void main(String[] args) {
        StringBuilder a = new StringBuilder("A");
        StringBuilder b = new StringBuilder("B");

        System.out.println(System.identityHashCode(a) + ", " + System.identityHashCode(b));
        swap(a, b);
        System.out.println(System.identityHashCode(a) + ", " + System.identityHashCode(b));
        System.out.println(a + " " + b);

        tricky(a, b);
        System.out.println(System.identityHashCode(a) + ", " + System.identityHashCode(b));
        System.out.println(a + " " + b);
    }
}