package librarymanagement;

public abstract class Member {
    private final String memberId;
    private String name;
    private String phone;
    private String email;
    private int borrowedBookCount;

    public Member(String memberId, String name, String phone, String email) {
        if (isBlank(memberId)) {
            throw new IllegalArgumentException("Member ID must not be empty.");
        }
        this.memberId = memberId.trim();
        setName(name);
        setPhone(phone);
        setEmail(email);
        this.borrowedBookCount = 0;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public int getBorrowedBookCount() {
        return borrowedBookCount;
    }

    public void setName(String name) {
        if (isBlank(name)) {
            throw new IllegalArgumentException("Member name must not be empty.");
        }
        this.name = name.trim();
    }

    public void setPhone(String phone) {
        if (isBlank(phone)) {
            throw new IllegalArgumentException("Phone must not be empty.");
        }
        this.phone = phone.trim();
    }

    public void setEmail(String email) {
        if (isBlank(email) || !email.contains("@")) {
            throw new IllegalArgumentException("Email is invalid.");
        }
        this.email = email.trim();
    }

    public boolean canBorrow() {
        return borrowedBookCount < getBorrowingLimit();
    }

    public void increaseBorrowedBookCount() {
        borrowedBookCount++;
    }

    public void decreaseBorrowedBookCount() {
        if (borrowedBookCount > 0) {
            borrowedBookCount--;
        }
    }

    public abstract int getBorrowingLimit();

    public abstract double calculateFine(int daysOverdue);

    public abstract String getMemberType();

    @Override
    public String toString() {
        return String.format("%-8s %-18s %-12s %-25s %-10s %-5d/%-5d",
                memberId, name, phone, email, getMemberType(), borrowedBookCount, getBorrowingLimit());
    }
}
