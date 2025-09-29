import java.util.Scanner;

// Main Application
public class LibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. List All Books");
            System.out.println("5. Add Member");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Book ID: ");
                    String id = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                }
                case 2 -> {
                    System.out.print("Book ID to remove: ");
                    String id = sc.nextLine();
                    library.removeBook(id);
                }
                case 3 -> {
                    System.out.print("Book ID to search: ");
                    String id = sc.nextLine();
                    Book book = library.searchBook(id);
                    System.out.println(book != null ? book : "Book not found.");
                }
                case 4 -> library.listAllBooks();
                case 5 -> {
                    System.out.print("Member ID: ");
                    String mid = sc.nextLine();
                    System.out.print("Member Name: ");
                    String name = sc.nextLine();
                    library.addMember(new Member(mid, name));
                }
                case 6 -> {
                    System.out.print("Book ID to issue: ");
                    String bid = sc.nextLine();
                    System.out.print("Member ID: ");
                    String mid = sc.nextLine();
                    library.issueBook(bid, mid);
                }
                case 7 -> {
                    System.out.print("Book ID to return: ");
                    String bid = sc.nextLine();
                    System.out.print("Member ID: ");
                    String mid = sc.nextLine();
                    library.returnBook(bid, mid);
                }
                case 8 -> {
                    System.out.println("Exiting... Bye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }
}
