package librarymanagement;

public class PremiumMember extends Member {
    private static final int BORROWING_LIMIT = 5;
    private static final double FINE_PER_DAY = 3000;

    public PremiumMember(String memberId, String name, String phone, String email) {
        super(memberId, name, phone, email);
    }

    @Override
    public int getBorrowingLimit() {
        return BORROWING_LIMIT;
    }

    @Override
    public double calculateFine(int daysOverdue) {
        if (daysOverdue <= 0) {
            return 0;
        }
        return daysOverdue * FINE_PER_DAY;
    }

    @Override
    public String getMemberType() {
        return "Premium";
    }
}
