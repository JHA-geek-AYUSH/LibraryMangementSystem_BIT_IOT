import java.util.*;

public class LibraryManagement {

    static ArrayList<Library> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        showBITHeader();     // BIT branding screen
        mainMenu();          // Start menu loop
    }

    // ===================== BIT BRANDING ===========================
    static void showBITHeader() {
        System.out.println("============================================================");
        System.out.println("           BANGALORE INSTITUTE OF TECHNOLOGY");
        System.out.println("   Department of CSE (IoT & Cyber Security incl. Blockchain)");
        System.out.println("------------------------------------------------------------");
        System.out.println("                LIBRARY MANAGEMENT SYSTEM");
        System.out.println("============================================================");
        System.out.println("                (Console Based Application)");
        System.out.println("============================================================\n");
    }
    // ===============================================================


    // ======================== MENU LOOP ============================
    static void mainMenu() {
        while (true) {
            System.out.println("\n------------------ MAIN MENU ------------------");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Edit Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  // flush

            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> editBook();
                case 4 -> deleteBook();
                case 5 -> {
                    System.out.println("\nThank you for using BIT Library System!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
    // ===============================================================


    // ========================= ADD BOOK =============================
    static void addBook() {
        System.out.println("\n--- ADD NEW BOOK ---");

        System.out.print("Book ID: ");
        String id = sc.nextLine();

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Author: ");
        String author = sc.nextLine();

        System.out.print("Publisher: ");
        String publisher = sc.nextLine();

        System.out.print("Year of Publication: ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("ISBN: ");
        String isbn = sc.nextLine();

        System.out.print("Number of Copies: ");
        int copies = sc.nextInt();
        sc.nextLine();

        books.add(new Library(id, title, author, publisher, year, isbn, copies));
        System.out.println("Book added successfully!");
    }
    // ===============================================================


    // ======================== VIEW BOOKS ===========================
    static void viewBooks() {
        System.out.println("\n--- BOOK LIST ---");

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        // Column headings with fixed width formatting
        String format = "%-8s | %-25s | %-20s | %-32s | %-6s | %-13s | %-6s%n";

        System.out.printf(format, "ID", "Title", "Author", "Publisher", "Year", "ISBN", "Copies");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        for (Library b : books) {
            System.out.printf(format,
                    b.id,
                    b.title,
                    b.author,
                    b.publisher,
                    b.year,
                    b.isbn,
                    b.copies
            );
        }
    }

    // ===============================================================


    // ======================== EDIT BOOK ============================
    static void editBook() {
        System.out.print("\nEnter Book ID to edit: ");
        String id = sc.nextLine();

        for (Library b : books) {
            if (b.id.equals(id)) {

                System.out.println("Editing book: " + b.title);

                System.out.print("New Title: ");
                b.title = sc.nextLine();

                System.out.print("New Author: ");
                b.author = sc.nextLine();

                System.out.print("New Publisher: ");
                b.publisher = sc.nextLine();

                System.out.print("New Year: ");
                b.year = sc.nextInt();
                sc.nextLine();

                System.out.print("New ISBN: ");
                b.isbn = sc.nextLine();

                System.out.print("New Copies: ");
                b.copies = sc.nextInt();
                sc.nextLine();

                System.out.println("Book updated successfully!");
                return;
            }
        }

        System.out.println("Book ID not found.");
    }
    // ===============================================================


    // ======================== DELETE BOOK ==========================
    static void deleteBook() {
        System.out.print("\nEnter Book ID to delete: ");
        String id = sc.nextLine();

        Iterator<Library> it = books.iterator();
        while (it.hasNext()) {
            if (it.next().id.equals(id)) {
                it.remove();
                System.out.println("Book deleted successfully!");
                return;
            }
        }

        System.out.println("Book ID not found.");
    }
}
