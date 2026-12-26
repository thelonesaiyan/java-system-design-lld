public class Book {
    private final String ISBN;
    private final String title;
    private final int totalCopies;
    private int availableCopies;

    Book(String ISBN, String title, int totalCopies) {
        if (ISBN == null || ISBN.equals("") || ISBN.length() < 1 || title == null ||
                title.equals("") || title.length() < 1 || totalCopies < 1) {
            throw new IllegalArgumentException("Incorrect details : " + ISBN + " " + title + " " + totalCopies);
        }
        this.ISBN = ISBN;
        this.title = title;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public void borrow(int count) {
        if (count <= 0 || this.availableCopies < count) {
            throw new IllegalStateException("Available Copies " + this.availableCopies +
                    " present and asked for " + count);
        } else {
            this.availableCopies -= count;
        }
    }

    public void returnBook(int count) {
        if (count > Integer.MAX_VALUE || count <= 0 || ((this.availableCopies + count) > this.totalCopies)) {
            throw new IllegalStateException("Cannot return Copies as returning " + count +
                    " is more then total copies of book " + this.totalCopies + " and available copies " +
                    this.availableCopies);
        } else {
            this.availableCopies += count;
        }
    }

    @Override
    public String toString() {
        return this.ISBN + "-" + this.title + " has " + this.availableCopies + " / " +
                this.totalCopies + " available.";
    }

    @Override
    public boolean equals(Object b) {
        if (this == b) return true;
        if (!(b instanceof Book bb)) return false;
        return this.ISBN.equals(bb.ISBN);
    }

    @Override
    public int hashCode() {
        return ISBN.hashCode();
    }
}