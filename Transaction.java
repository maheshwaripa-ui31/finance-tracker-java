import java.time.LocalDate;

// ABSTRACT CLASS
abstract class Transaction {
    private double amount;
    private String category;
    private String description;
    private LocalDate date;

    public Transaction(double amount, String category, String description) {
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = LocalDate.now();
    }

    // ENCAPSULATION
    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    // ABSTRACTION
    public abstract String getType();
    public abstract double getSignedAmount();
    public abstract void displayDetails();
}
