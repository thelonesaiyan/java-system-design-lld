public class Main {
    public static void main(String[] args) {
        Book A = new Book("lld-1", "LLD", 4);
        System.out.println("A:" + A);
        try {
            Book B = new Book(null, null, 5);
            System.out.println(B);
        } catch (Exception e) {
            System.out.println("B is not created because :: " + e);
        }
        try {
            Book C = new Book("", "", 3);
            System.out.println(C);
        } catch (Exception e) {
            System.out.println("C is not created because :: " + e);
        }
        try {
            Book D = new Book("hld-1", "HLD", 0);
            System.out.println(D);
        } catch (Exception e) {
            System.out.println("D is not created because :: " + e);
        }
        Book E = new Book("cs-1", "CS", 3);
        System.out.println("E: " + E);

        // 2 books borrowed from A
        A.borrow(2);
        System.out.println("After borrowing 2 books A has " + A);

        try {
            A.borrow(3);
        } catch (Exception e) {
            System.out.println("Error in borrowing 3 books from A " + e);
        }

        // 2 books borrowed from E
        E.borrow(2);
        System.out.println("After borrowing 2 books E has " + E);

        try {
            E.returnBook(12);
        } catch (Exception e) {
            System.out.println("Error in returning 12 books from E " + e);
        }

    }
}