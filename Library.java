import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Library Class manages Books and Members
public class Library {
    private Map<String, Book> books;       // Key: Book ID
    private Map<String, Member> members;   // Key: Member ID

    // Constructor
    public Library() {
        books = new HashMap<>();
        members = new HashMap<>();
    }

    // Add a Book
    public void addBook(Book book) {
        books.put(book.getId(), book);
        System.out.println("Book added: " + book);
    }

    // Remove a Book
    public void removeBook(String bookId) {
        Book removed = books.remove(bookId);
        if (removed != null) {
            System.out.println("Book removed: " + removed);
        } else {
            System.out.println("Book not found with ID: " + bookId);
        }
    }

    // Search a Book by ID
    public Book searchBook(String bookId) {
        return books.get(bookId);
    }

    // List all books
    public void listAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        for (Book b : books.values()) {
            System.out.println(b);
        }
    }

    // Add a Member
    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
        System.out.println("Member added: " + member);
    }

    // Issue a Book to Member
    public void issueBook(String bookId, String memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null) {
            System.out.println("Book not found with ID: " + bookId);
            return;
        }
        if (member == null) {
            System.out.println("Member not found with ID: " + memberId);
            return;
        }
        if (member.borrowBook(book)) {
            System.out.println("Book issued to member: " + member.getName());
        } else {
            System.out.println("Book is already issued.");
        }
    }

    // Return a Book from Member
    public void returnBook(String bookId, String memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid Book ID or Member ID.");
            return;
        }

        if (member.returnBook(book)) {
            System.out.println("Book returned by member: " + member.getName());
        } else {
            System.out.println("This member did not borrow this book.");
        }
    }
}
