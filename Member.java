import java.util.ArrayList;
import java.util.List;

// Represents a Library Member
public class Member {
    private String memberId;
    private String name;
    private List<Book> borrowedBooks;

    // Constructor
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    // Borrow a book
    public boolean borrowBook(Book book) {
        if (!book.isIssued()) {
            borrowedBooks.add(book);
            book.setIssued(true);
            return true;
        }
        return false;
    }

    // Return a book
    public boolean returnBook(Book book) {
        if (borrowedBooks.remove(book)) {
            book.setIssued(false);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Member[ID=" + memberId + ", Name=" + name +
               ", BorrowedBooks=" + borrowedBooks.size() + "]";
    }
}
