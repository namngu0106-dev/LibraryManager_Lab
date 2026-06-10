package librarymanagement;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BorrowingTransaction {
    private final String transactionId;
    private final String bookId;
    private final String memberId;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;
    private String status;

    public BorrowingTransaction(String transactionId, String bookId, String memberId, LocalDate borrowDate) {
        if (isBlank(transactionId) || isBlank(bookId) || isBlank(memberId) || borrowDate == null) {
            throw new IllegalArgumentException("Transaction information is invalid.");
        }
        this.transactionId = transactionId.trim();
        this.bookId = bookId.trim();
        this.memberId = memberId.trim();
        this.borrowDate = borrowDate;
        this.dueDate = borrowDate.plusDays(7);
        this.returnDate = null;
        this.fine = 0;
        this.status = "Borrowed";
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getFine() {
        return fine;
    }

    public String getStatus() {
        return status;
    }

    public boolean isReturned() {
        return "Returned".equalsIgnoreCase(status);
    }

    public int getDaysOverdue(LocalDate checkingDate) {
        if (checkingDate == null || !checkingDate.isAfter(dueDate)) {
            return 0;
        }
        return (int) ChronoUnit.DAYS.between(dueDate, checkingDate);
    }

    public void markReturned(LocalDate returnDate, double fine) {
        if (returnDate == null) {
            throw new IllegalArgumentException("Return date must not be empty.");
        }
        if (returnDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException("Return date must be after borrow date.");
        }
        this.returnDate = returnDate;
        this.fine = fine;
        this.status = "Returned";
    }

    @Override
    public String toString() {
        String returned = returnDate == null ? "N/A" : returnDate.toString();
        return String.format("%-8s %-8s %-8s %-12s %-12s %-12s %-10s %,.0f VND",
                transactionId, bookId, memberId, borrowDate, dueDate, returned, status, fine);
    }
}
