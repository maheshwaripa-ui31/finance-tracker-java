// INHERITANCE
class Expense extends Transaction {

    public Expense(double amount, String category, String description) {
        super(amount, category, description);
    }

    // POLYMORPHISM
    @Override
    public String getType() {
        return "Expense";
    }

    @Override
    public double getSignedAmount() {
        return -getAmount();
    }

    @Override
    public void displayDetails() {
        System.out.println("Expense: Rs." + getAmount()
                + " | Category: " + getCategory()
                + " | Description: " + getDescription()
                + " | Date: " + getDate());
    }
}
