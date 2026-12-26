public class Main {
    public static void main(String[] args) {
        Book lldBook = new Book("lld-1", "LLD", 4);
        System.out.println("lldBook: " + lldBook);
        try {
            Book nullBook = new Book(null, null, 5);
            System.out.println(nullBook);
        } catch (Exception e) {
            System.out.println("nullBook is not created because :: " + e);
        }
        try {
            Book emptyBook = new Book("", "", 3);
            System.out.println(emptyBook);
        } catch (Exception e) {
            System.out.println("emptyBook is not created because :: " + e);
        }
        try {
            Book hldBook = new Book("hld-1", "HLD", 0);
            System.out.println(hldBook);
        } catch (Exception e) {
            System.out.println("hldBook is not created because :: " + e);
        }
        Book csBook = new Book("cs-1", "CS", 3);
        System.out.println("csBook: " + csBook);

        // 2 books borrowed from A
        lldBook.borrow(2);
        System.out.println("After borrowing 2 books lldBook has " + lldBook);

        try {
            lldBook.borrow(3);
        } catch (Exception e) {
            System.out.println("Error in borrowing 3 books from A " + e);
        }

        try {
            lldBook.borrow(-2);
        } catch (Exception e) {
            System.out.println("Error in borrowing -2 books from A " + e);
        }

        lldBook.returnBook(2);
        System.out.println("After returning 2 books lldBook has " + lldBook);


        // 2 books borrowed from E
        csBook.borrow(2);
        System.out.println("After borrowing 2 books csBook has " + csBook);

        try {
            csBook.returnBook(12);
        } catch (Exception e) {
            System.out.println("Error in returning 12 books from csBook " + e);
        }

    }
}