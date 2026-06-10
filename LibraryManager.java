package librarymanagement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class LibraryManager {
    private final ArrayList<Book> books;
    private final ArrayList<Member> members;
    private final ArrayList<BorrowingTransaction> transactions;
    private int nextTransactionNumber;

    public LibraryManager() {
        books = new ArrayList<Book>();
        members = new ArrayList<Member>();
        transactions = new ArrayList<BorrowingTransaction>();
        nextTransactionNumber = 1;
    }

    public void addSampleData() {
        if (!books.isEmpty() || !members.isEmpty()) {
            return;
        }
        addBook(new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald", "Classic", 1925, 5));
        addBook(new Book("B002", "1984", "George Orwell", "Dystopian", 1949, 3));
        addBook(new Book("B003", "Clean Code", "Robert Martin", "Programming", 2008, 2));
        addMember(new RegularMember("M001", "Nguyen Van A", "0901111111", "a@gmail.com"));
        addMember(new PremiumMember("M002", "Tran Thi B", "0902222222", "b@gmail.com"));
    }

    public boolean addBook(Book book) {
        if (book == null || findBookById(book.getBookId()) != null) {
            return false;
        }
        books.add(book);
        return true;
    }

    public boolean updateBook(String bookId, String title, String author, String genre, Integer year, Integer quantity) {
        Book book = findBookById(bookId);
        if (book == null) {
            return false;
        }
        if (!isBlank(title)) {
            book.setTitle(title);
        }
        if (!isBlank(author)) {
            book.setAuthor(author);
        }
        if (!isBlank(genre)) {
            book.setGenre(genre);
        }
        if (year != null) {
            book.setPublicationYear(year.intValue());
        }
        if (quantity != null) {
            book.setQuantity(quantity.intValue());
        }
        return true;
    }

    public boolean removeBook(String bookId) {
        Book book = findBookById(bookId);
        if (book == null || hasActiveBorrowingForBook(bookId)) {
            return false;
        }
        books.remove(book);
        return true;
    }

    public Book findBookById(String bookId) {
        if (isBlank(bookId)) {
            return null;
        }
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(bookId.trim())) {
                return book;
            }
        }
        return null;
    }

    public ArrayList<Book> searchBooks(String keyword) {
        ArrayList<Book> result = new ArrayList<Book>();
        if (keyword == null) {
            return result;
        }
        String key = keyword.toLowerCase().trim();
        for (Book book : books) {
            if (book.getBookId().toLowerCase().contains(key)
                    || book.getTitle().toLowerCase().contains(key)
                    || book.getAuthor().toLowerCase().contains(key)
                    || book.getGenre().toLowerCase().contains(key)) {
                result.add(book);
            }
        }
        return result;
    }

    public void displayAllBooks() {
        printBookHeader();
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public boolean addMember(Member member) {
        if (member == null || findMemberById(member.getMemberId()) != null) {
            return false;
        }
        members.add(member);
        return true;
    }

    public boolean updateMember(String memberId, String name, String phone, String email) {
        Member member = findMemberById(memberId);
        if (member == null) {
            return false;
        }
        if (!isBlank(name)) {
            member.setName(name);
        }
        if (!isBlank(phone)) {
            member.setPhone(phone);
        }
        if (!isBlank(email)) {
            member.setEmail(email);
        }
        return true;
    }

    public boolean removeMember(String memberId) {
        Member member = findMemberById(memberId);
        if (member == null || hasActiveBorrowingForMember(memberId)) {
            return false;
        }
        members.remove(member);
        return true;
    }

    public Member findMemberById(String memberId) {
        if (isBlank(memberId)) {
            return null;
        }
        for (Member member : members) {
            if (member.getMemberId().equalsIgnoreCase(memberId.trim())) {
                return member;
            }
        }
        return null;
    }

    public ArrayList<Member> searchMembers(String keyword) {
        ArrayList<Member> result = new ArrayList<Member>();
        if (keyword == null) {
            return result;
        }
        String key = keyword.toLowerCase().trim();
        for (Member member : members) {
            if (member.getMemberId().toLowerCase().contains(key)
                    || member.getName().toLowerCase().contains(key)) {
                result.add(member);
            }
        }
        return result;
    }

    public void displayAllMembers() {
        printMemberHeader();
        for (Member member : members) {
            System.out.println(member);
        }
    }

    public String borrowBook(String memberId, String bookId, LocalDate borrowDate) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);

        if (member == null) {
            return "Fail: Member does not exist.";
        }
        if (book == null) {
            return "Fail: Book does not exist.";
        }
        if (borrowDate == null || borrowDate.isAfter(LocalDate.now())) {
            return "Fail: Borrow date must be current or in the past.";
        }
        if (!book.isAvailable()) {
            return "Fail: Book is out of stock.";
        }
        if (!member.canBorrow()) {
            return "Fail: Member has reached borrowing limit.";
        }

        String transactionId = String.format("T%03d", nextTransactionNumber++);
        BorrowingTransaction transaction = new BorrowingTransaction(transactionId, book.getBookId(), member.getMemberId(), borrowDate);
        transactions.add(transaction);
        book.decreaseQuantity();
        book.increaseBorrowedCount();
        member.increaseBorrowedBookCount();
        return "Success: Book borrowed successfully. Transaction ID: " + transactionId;
    }

    public String returnBook(String memberId, String bookId, LocalDate returnDate) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);
        BorrowingTransaction transaction = findActiveTransaction(memberId, bookId);

        if (member == null) {
            return "Fail: Member does not exist.";
        }
        if (book == null) {
            return "Fail: Book does not exist.";
        }
        if (transaction == null) {
            return "Fail: No active borrowing transaction found.";
        }
        if (returnDate == null || returnDate.isBefore(transaction.getBorrowDate())) {
            return "Fail: Return date must be after borrow date.";
        }

        int daysOverdue = transaction.getDaysOverdue(returnDate);
        double fine = member.calculateFine(daysOverdue);
        transaction.markReturned(returnDate, fine);
        book.increaseQuantity();
        member.decreaseBorrowedBookCount();

        if (fine > 0) {
            return String.format("Success: Book returned. Overdue fine: %,.0f VND.", fine);
        }
        return "Success: Book returned. No overdue fine.";
    }

    public void displayCurrentlyBorrowedBooks() {
        printTransactionHeader();
        for (BorrowingTransaction transaction : transactions) {
            if (!transaction.isReturned()) {
                System.out.println(transaction);
            }
        }
    }

    public void displayMemberHistory(String memberId) {
        printTransactionHeader();
        for (BorrowingTransaction transaction : transactions) {
            if (transaction.getMemberId().equalsIgnoreCase(memberId)) {
                System.out.println(transaction);
            }
        }
    }

    public void displayOverdueBooks() {
        System.out.printf("%-8s %-8s %-8s %-12s %-12s %-12s\n", "TransID", "BookID", "MemberID", "BorrowDate", "DueDate", "DaysLate");
        System.out.println("----------------------------------------------------------------");
        for (BorrowingTransaction transaction : transactions) {
            if (!transaction.isReturned()) {
                int lateDays = transaction.getDaysOverdue(LocalDate.now());
                if (lateDays > 0) {
                    System.out.printf("%-8s %-8s %-8s %-12s %-12s %-12d\n",
                            transaction.getTransactionId(), transaction.getBookId(), transaction.getMemberId(),
                            transaction.getBorrowDate(), transaction.getDueDate(), lateDays);
                }
            }
        }
    }

    public void displayPopularBooks() {
        ArrayList<Book> copiedBooks = new ArrayList<Book>(books);
        Collections.sort(copiedBooks, new Comparator<Book>() {
            @Override
            public int compare(Book b1, Book b2) {
                return b2.getBorrowedCount() - b1.getBorrowedCount();
            }
        });
        System.out.printf("%-8s %-25s %-15s\n", "BookID", "Title", "TimesBorrowed");
        System.out.println("----------------------------------------------------");
        for (Book book : copiedBooks) {
            System.out.printf("%-8s %-25s %-15d\n", book.getBookId(), book.getTitle(), book.getBorrowedCount());
        }
    }

    public void displayTopBorrowingMembers() {
        System.out.printf("%-8s %-18s %-15s\n", "MemberID", "Name", "TotalBorrowings");
        System.out.println("------------------------------------------------");
        for (Member member : members) {
            int total = 0;
            for (BorrowingTransaction transaction : transactions) {
                if (transaction.getMemberId().equalsIgnoreCase(member.getMemberId())) {
                    total++;
                }
            }
            System.out.printf("%-8s %-18s %-15d\n", member.getMemberId(), member.getName(), total);
        }
    }

    private BorrowingTransaction findActiveTransaction(String memberId, String bookId) {
        for (BorrowingTransaction transaction : transactions) {
            if (!transaction.isReturned()
                    && transaction.getMemberId().equalsIgnoreCase(memberId)
                    && transaction.getBookId().equalsIgnoreCase(bookId)) {
                return transaction;
            }
        }
        return null;
    }

    private boolean hasActiveBorrowingForBook(String bookId) {
        for (BorrowingTransaction transaction : transactions) {
            if (!transaction.isReturned() && transaction.getBookId().equalsIgnoreCase(bookId)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasActiveBorrowingForMember(String memberId) {
        for (BorrowingTransaction transaction : transactions) {
            if (!transaction.isReturned() && transaction.getMemberId().equalsIgnoreCase(memberId)) {
                return true;
            }
        }
        return false;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static void printBookHeader() {
        System.out.printf("%-8s %-25s %-20s %-15s %-6s %-5s %-8s\n",
                "BookID", "Title", "Author", "Genre", "Year", "Qty", "Borrowed");
        System.out.println("-------------------------------------------------------------------------------------------");
    }

    public static void printMemberHeader() {
        System.out.printf("%-8s %-18s %-12s %-25s %-10s %-11s\n",
                "MemberID", "Name", "Phone", "Email", "Type", "Borrowed");
        System.out.println("--------------------------------------------------------------------------------");
    }

    public static void printTransactionHeader() {
        System.out.printf("%-8s %-8s %-8s %-12s %-12s %-12s %-10s %-10s\n",
                "TransID", "BookID", "MemberID", "BorrowDate", "DueDate", "ReturnDate", "Status", "Fine");
        System.out.println("-------------------------------------------------------------------------------------------");
    }
}
