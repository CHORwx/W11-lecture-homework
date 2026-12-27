package q3;

public class BookLoan extends Loan {
    private static final int DEFAULT_DAYS = 14;

    private int days;

    public BookLoan(String title, int days) {
        super(title);
        this.days = days;
    }

    public BookLoan(String title) {
        this(title, DEFAULT_DAYS);
    }

    public int getDays() {
        return days;
    }
}
