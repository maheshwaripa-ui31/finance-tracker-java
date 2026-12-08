// INHERITANCE
class Income extends Transaction {

    public Income(double amount, String category, String description) {
        super(amount, category, description);
    }

    // POLYMORPHISM
    @Override
    public String getType() {
        return "Income";
    }

    @Override
    public double getSignedAmount() {
        return getAmount();
    }

    @Override
    public void displayDetails() {
        System.out.println("Income: Rs." + getAmount()
                + " | Category: " + getCategory()
                + " | Description: " + getDescription()
                + " | Date: " + getDate());
    }
}
