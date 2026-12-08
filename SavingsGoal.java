// SAVINGS GOAL CLASS
class SavingsGoal {
    private String goalName;
    private double targetAmount;
    private double savedAmount;

    public SavingsGoal(String goalName, double targetAmount) {
        this.goalName = goalName;
        this.targetAmount = targetAmount;
        this.savedAmount = 0;
    }

    public String getGoalName() {
        return goalName;
    }

    public double getTargetAmount() {
        return targetAmount;
    }

    public double getSavedAmount() {
        return savedAmount;
    }

    public void addSavings(double amount) {
        if (amount > 0 && savedAmount + amount <= targetAmount) {
            savedAmount += amount;
            System.out.println("Savings added successfully!");
        } else {
            System.out.println("Invalid amount or target exceeded!");
        }
    }

    public void displayGoal() {
        System.out.println("Goal: " + goalName);
        System.out.println("Target Amount: Rs." + targetAmount);
        System.out.println("Saved Amount: Rs." + savedAmount);
        System.out.println("Remaining: Rs."
                + (targetAmount - savedAmount));
    }
}
