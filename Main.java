package librarymanagement;

import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    private static final LibraryManager manager = new LibraryManager();

    public static void main(String[] args) {
        manager.addSampleData();
        runMainMenu();
    }

    private static void runMainMenu() {
        while (true) {
            System.out.println("\n======================================");
            System.out.println("LIBRARY MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Manage Books");
            System.out.println("2. Manage Members");
            System.out.println("3. Borrowing/Returning");
            System.out.println("4. Reports");
            System.out.println("5. Exit");
            System.out.println("--------------------------------------");
            int choice = InputUtil.readInt("Choose an option: ", 1, 5);

            switch (choice) {
                case 1:
                    manageBooks();
                    break;
                case 2:
                    manageMembers();
                    break;
                case 3:
                    manageBorrowing();
                    break;
                case 4:
                    manageReports();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void manageBooks() {
        while (true) {
            System.out.println("\n----------- BOOK MANAGEMENT -----------");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Remove Book");
            System.out.println("4. View All Books");
            System.out.println("5. Search Books");
            System.out.println("0. Back");
            int choice = InputUtil.readInt("Choose an option: ", 0, 5);

            switch (choice) {
                case 1:
                    addBookUI();
                    break;
                case 2:
                    updateBookUI();
                    break;
                case 3:
                    removeBookUI();
                    break;
                case 4:
                    manager.displayAllBooks();
                    InputUtil.pressEnterToContinue();
                    break;
                case 5:
                    searchBooksUI();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addBookUI() {
        System.out.println("\n----------- ADD BOOK -----------");
        try {
            String id = InputUtil.readNonEmpty("Book ID: ");
            String title = InputUtil.readNonEmpty("Title: ");
            String author = InputUtil.readNonEmpty("Author: ");
            String genre = InputUtil.readNonEmpty("Genre: ");
            int year = InputUtil.readInt("Publication Year: ", 1000, 2100);
            int quantity = InputUtil.readInt("Quantity: ", 0, 100000);
            boolean success = manager.addBook(new Book(id, title, author, genre, year, quantity));
            if (success) {
                System.out.println("Output: Book added successfully.");
            } else {
                System.out.println("Output: Failed. Book ID already exists.");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Output: Failed. " + ex.getMessage());
        }
        InputUtil.pressEnterToContinue();
    }

    private static void updateBookUI() {
        System.out.println("\n----------- UPDATE BOOK -----------");
        try {
            String id = InputUtil.readNonEmpty("Enter Book ID: ");
            Book book = manager.findBookById(id);
            if (book == null) {
                System.out.println("Output: Failed. Book not found.");
                InputUtil.pressEnterToContinue();
                return;
            }

            System.out.println("Current Information:");
            LibraryManager.printBookHeader();
            System.out.println(book);
            String title = InputUtil.readOptional("New Title (leave blank to skip): ");
            String author = InputUtil.readOptional("New Author (leave blank to skip): ");
            String genre = InputUtil.readOptional("New Genre (leave blank to skip): ");
            Integer year = InputUtil.readOptionalInt("New Publication Year (leave blank to skip): ", 1000, 2100);
            Integer quantity = InputUtil.readOptionalInt("New Quantity (leave blank to skip): ", 0, 100000);

            boolean success = manager.updateBook(id, title, author, genre, year, quantity);
            System.out.println(success ? "Output: Book updated successfully." : "Output: Failed.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Output: Failed. " + ex.getMessage());
        }
        InputUtil.pressEnterToContinue();
    }

    private static void removeBookUI() {
        System.out.println("\n----------- REMOVE BOOK -----------");
        String id = InputUtil.readNonEmpty("Enter Book ID: ");
        boolean success = manager.removeBook(id);
        if (success) {
            System.out.println("Output: Book removed successfully.");
        } else {
            System.out.println("Output: Failed. Book not found or currently borrowed.");
        }
        InputUtil.pressEnterToContinue();
    }

    private static void searchBooksUI() {
        System.out.println("\n----------- SEARCH BOOKS -----------");
        String keyword = InputUtil.readNonEmpty("Enter keyword: ");
        ArrayList<Book> result = manager.searchBooks(keyword);
        LibraryManager.printBookHeader();
        for (Book book : result) {
            System.out.println(book);
        }
        if (result.isEmpty()) {
            System.out.println("No book found.");
        }
        InputUtil.pressEnterToContinue();
    }

    private static void manageMembers() {
        while (true) {
            System.out.println("\n----------- MEMBER MANAGEMENT -----------");
            System.out.println("1. Add Member");
            System.out.println("2. Update Member");
            System.out.println("3. Remove Member");
            System.out.println("4. View All Members");
            System.out.println("5. Search Members");
            System.out.println("0. Back");
            int choice = InputUtil.readInt("Choose an option: ", 0, 5);

            switch (choice) {
                case 1:
                    addMemberUI();
                    break;
                case 2:
                    updateMemberUI();
                    break;
                case 3:
                    removeMemberUI();
                    break;
                case 4:
                    manager.displayAllMembers();
                    InputUtil.pressEnterToContinue();
                    break;
                case 5:
                    searchMembersUI();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addMemberUI() {
        System.out.println("\n----------- ADD MEMBER -----------");
        try {
            String id = InputUtil.readNonEmpty("Member ID: ");
            String name = InputUtil.readNonEmpty("Name: ");
            String phone = InputUtil.readNonEmpty("Phone: ");
            String email = InputUtil.readNonEmpty("Email: ");
            System.out.println("Member Type: 1. Regular  2. Premium");
            int type = InputUtil.readInt("Choose type: ", 1, 2);
            Member member;
            if (type == 1) {
                member = new RegularMember(id, name, phone, email);
            } else {
                member = new PremiumMember(id, name, phone, email);
            }
            boolean success = manager.addMember(member);
            System.out.println(success ? "Output: Member added successfully." : "Output: Failed. Member ID already exists.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Output: Failed. " + ex.getMessage());
        }
        InputUtil.pressEnterToContinue();
    }

    private static void updateMemberUI() {
        System.out.println("\n----------- UPDATE MEMBER -----------");
        try {
            String id = InputUtil.readNonEmpty("Enter Member ID: ");
            Member member = manager.findMemberById(id);
            if (member == null) {
                System.out.println("Output: Failed. Member not found.");
                InputUtil.pressEnterToContinue();
                return;
            }
            System.out.println("Current Information:");
            LibraryManager.printMemberHeader();
            System.out.println(member);
            String name = InputUtil.readOptional("New Name (leave blank to skip): ");
            String phone = InputUtil.readOptional("New Phone (leave blank to skip): ");
            String email = InputUtil.readOptional("New Email (leave blank to skip): ");
            boolean success = manager.updateMember(id, name, phone, email);
            System.out.println(success ? "Output: Member updated successfully." : "Output: Failed.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Output: Failed. " + ex.getMessage());
        }
        InputUtil.pressEnterToContinue();
    }

    private static void removeMemberUI() {
        System.out.println("\n----------- REMOVE MEMBER -----------");
        String id = InputUtil.readNonEmpty("Enter Member ID: ");
        boolean success = manager.removeMember(id);
        if (success) {
            System.out.println("Output: Member removed successfully.");
        } else {
            System.out.println("Output: Failed. Member not found or still has borrowed books.");
        }
        InputUtil.pressEnterToContinue();
    }

    private static void searchMembersUI() {
        System.out.println("\n----------- SEARCH MEMBERS -----------");
        String keyword = InputUtil.readNonEmpty("Enter keyword: ");
        ArrayList<Member> result = manager.searchMembers(keyword);
        LibraryManager.printMemberHeader();
        for (Member member : result) {
            System.out.println(member);
        }
        if (result.isEmpty()) {
            System.out.println("No member found.");
        }
        InputUtil.pressEnterToContinue();
    }

    private static void manageBorrowing() {
        while (true) {
            System.out.println("\n----------- BORROWING / RETURNING -----------");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. View Currently Borrowed Books");
            System.out.println("4. View Member Borrowing History");
            System.out.println("0. Back");
            int choice = InputUtil.readInt("Choose an option: ", 0, 4);

            switch (choice) {
                case 1:
                    borrowBookUI();
                    break;
                case 2:
                    returnBookUI();
                    break;
                case 3:
                    manager.displayCurrentlyBorrowedBooks();
                    InputUtil.pressEnterToContinue();
                    break;
                case 4:
                    String memberId = InputUtil.readNonEmpty("Member ID: ");
                    manager.displayMemberHistory(memberId);
                    InputUtil.pressEnterToContinue();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void borrowBookUI() {
        System.out.println("\n----------- BORROW BOOK -----------");
        String memberId = InputUtil.readNonEmpty("Member ID: ");
        String bookId = InputUtil.readNonEmpty("Book ID: ");
        LocalDate borrowDate = InputUtil.readDate("Borrow Date");
        String result = manager.borrowBook(memberId, bookId, borrowDate);
        System.out.println("Output: " + result);
        InputUtil.pressEnterToContinue();
    }

    private static void returnBookUI() {
        System.out.println("\n----------- RETURN BOOK -----------");
        String memberId = InputUtil.readNonEmpty("Member ID: ");
        String bookId = InputUtil.readNonEmpty("Book ID: ");
        LocalDate returnDate = InputUtil.readDate("Return Date");
        String result = manager.returnBook(memberId, bookId, returnDate);
        System.out.println("Output: " + result);
        InputUtil.pressEnterToContinue();
    }

    private static void manageReports() {
        while (true) {
            System.out.println("\n----------- REPORTS -----------");
            System.out.println("1. Currently Borrowed Books");
            System.out.println("2. Overdue Books");
            System.out.println("3. Most Popular Books");
            System.out.println("4. Members With Most Borrowings");
            System.out.println("0. Back");
            int choice = InputUtil.readInt("Choose an option: ", 0, 4);

            switch (choice) {
                case 1:
                    manager.displayCurrentlyBorrowedBooks();
                    InputUtil.pressEnterToContinue();
                    break;
                case 2:
                    manager.displayOverdueBooks();
                    InputUtil.pressEnterToContinue();
                    break;
                case 3:
                    manager.displayPopularBooks();
                    InputUtil.pressEnterToContinue();
                    break;
                case 4:
                    manager.displayTopBorrowingMembers();
                    InputUtil.pressEnterToContinue();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
