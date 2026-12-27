package q3;

public class Q3 {
    public static void main(String[] args) {
        BookLoan javaBasics = new BookLoan("Java Basics");
        BookLoan algorithms = new BookLoan("Algorithms", 7);
        System.out.println(javaBasics.getTitle() + " - " + javaBasics.getDays() + " days");
        System.out.println(algorithms.getTitle() + " - " + algorithms.getDays() + " days");
    }
}

//  the one-argument constructor starts, immediately calls this(title, 14), which invokes the two-argument constructor, which calls super(title) to run Loan's constructor first, then sets days. If you remove super(title), the compiler inserts an implicit super() — a call to Loan's no-argument constructor — which doesn't exist, so compilation fails with "constructor Loan in class Loan cannot be applied to given types". The title field would never be set even if it compiled.