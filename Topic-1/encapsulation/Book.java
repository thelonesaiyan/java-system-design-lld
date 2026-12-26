public class Book {
    private final String ISBN;
    private final String title;
    private int totalCopies;
    private int availableCopies;

    Book(String ISBN, String title, int totalCopies) {
        if (ISBN == null || ISBN == "" || ISBN.length() < 1 || title == null ||
                title == "" || title.length() < 1 || totalCopies < 1) {
            throw new IllegalArgumentException("Incorrect details : " + ISBN + " " + title + " " + totalCopies);
        }
        this.ISBN = ISBN;
        this.title = title;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public boolean borrow(int count) {
        if (this.availableCopies < count) {
            throw new IllegalArgumentException("Available Copies " + this.availableCopies +
                    " present and asked for " + count);
        } else {
            this.availableCopies -= count;
            return true;
        }
    }

    public boolean returnBook(int count) {
        if ((this.availableCopies + count) > this.totalCopies) {
            throw new IllegalArgumentException("Cannot return Copies as returning " + count +
                    " is more then total copies of book " + this.totalCopies + " and available copies " +
                    this.availableCopies);
        } else {
            this.availableCopies += count;
            return true;
        }
    }

    @Override
    public String toString() {
        return this.ISBN + "-" + this.title + " has " + this.availableCopies + " / " +
                this.totalCopies + " available.";
    }
}