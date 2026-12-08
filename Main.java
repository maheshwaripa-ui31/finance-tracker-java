import java.util.*;
import java.time.YearMonth;

// MAIN CLASS
public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Transaction> transactions = new ArrayList<>();
    static ArrayList<Budget> budgets = new ArrayList<>();
    static ArrayList<SavingsGoal> goals = new ArrayList<>();

    // INPUT METHODS
    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                double value = Double.parseDouble(sc.nextLine());

                if (value > 0) {
                    return value;
                }

                System.out.println("Amount must be greater than zero.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    static String readText(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    // ADD INCOME
    static void addIncome() {
        double amount = readDouble("Enter income amount: ");
        String category = readText("Enter income category: ");
        String description = readText("Enter description: ");

        transactions.add(new Income(amount, category, description));

        System.out.println("Income added successfully!");
    }

    // ADD EXPENSE
    static void addExpense() {
        double amount = readDouble("Enter expense amount: ");
        String category = readText("Enter expense category: ");
        String description = readText("Enter description: ");

        transactions.add(new Expense(amount, category, description));

        System.out.println("Expense added successfully!");

        checkBudget(category);
    }

    // VIEW TRANSACTIONS
    static void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.println("\n----- TRANSACTION HISTORY -----");

        for (Transaction t : transactions) {
            t.displayDetails();
        }
    }

    // SET BUDGET
    static void setBudget() {
        String category = readText("Enter budget category: ");
        double limit = readDouble("Enter budget limit: ");

        for (Budget b : budgets) {
            if (b.getCategory().equalsIgnoreCase(category)) {
                b.setLimit(limit);
                System.out.println("Budget updated successfully!");
                return;
            }
        }

        budgets.add(new Budget(category, limit));
        System.out.println("Budget created successfully!");
    }

    // CALCULATE CATEGORY EXPENSE
    static double getCategoryExpense(String category) {
        double total = 0;

        for (Transaction t : transactions) {
            if (t instanceof Expense &&
                t.getCategory().equalsIgnoreCase(category)) {
                total += t.getAmount();
            }
        }

        return total;
    }

    // CHECK BUDGET
    static void checkBudget(String category) {
        for (Budget b : budgets) {
            if (b.getCategory().equalsIgnoreCase(category)) {

                double spent = getCategoryExpense(category);

                System.out.println("Budget Limit: Rs." + b.getLimit());
                System.out.println("Total Spent: Rs." + spent);

                if (spent > b.getLimit()) {
                    System.out.println("Warning! Budget exceeded.");
                } else {
                    System.out.println("You are within your budget.");
                }

                return;
            }
        }
    }

    // VIEW BUDGETS
    static void viewBudgets() {
        if (budgets.isEmpty()) {
            System.out.println("No budgets created.");
            return;
        }

        System.out.println("\n----- BUDGET DETAILS -----");

        for (Budget b : budgets) {
            double spent = getCategoryExpense(b.getCategory());

            System.out.println("Category: " + b.getCategory());
            System.out.println("Budget: Rs." + b.getLimit());
            System.out.println("Spent: Rs." + spent);
            System.out.println("Remaining: Rs."
                    + (b.getLimit() - spent));
            System.out.println("-------------------------");
        }
    }

    // CREATE SAVINGS GOAL
    static void createSavingsGoal() {
        String name = readText("Enter savings goal name: ");
        double target = readDouble("Enter target amount: ");

        goals.add(new SavingsGoal(name, target));

        System.out.println("Savings goal created successfully!");
    }

    // ADD SAVINGS
    static void addToSavings() {
        if (goals.isEmpty()) {
            System.out.println("Create a savings goal first.");
            return;
        }

        viewGoals();

        int index = readInt("Select goal number: ");

        if (index < 1 || index > goals.size()) {
            System.out.println("Invalid goal number.");
            return;
        }

        double amount = readDouble("Enter savings amount: ");

        goals.get(index - 1).addSavings(amount);
    }

    // VIEW SAVINGS GOALS
    static void viewGoals() {
        if (goals.isEmpty()) {
            System.out.println("No savings goals available.");
            return;
        }

        System.out.println("\n----- SAVINGS GOALS -----");

        for (int i = 0; i < goals.size(); i++) {
            System.out.println("Goal Number: " + (i + 1));
            goals.get(i).displayGoal();
            System.out.println("-------------------------");
        }
    }

    // NEW FEATURE: TOTAL SAVINGS
    static void totalSavings() {
        double total = 0;

        if (goals.isEmpty()) {
            System.out.println("No savings goals available.");
            return;
        }

        System.out.println("\n----- INDIVIDUAL SAVINGS -----");

        for (SavingsGoal goal : goals) {
            System.out.println(goal.getGoalName()
                    + ": Rs." + goal.getSavedAmount());

            total += goal.getSavedAmount();
        }

        System.out.println("------------------------------");
        System.out.println("TOTAL SAVINGS: Rs." + total);
    }

    // MONTHLY FINANCIAL REPORT
    static void monthlyReport() {
        YearMonth currentMonth = YearMonth.now();

        double totalIncome = 0;
        double totalExpense = 0;
        double totalSavings = 0;

        for (Transaction t : transactions) {

            if (YearMonth.from(t.getDate()).equals(currentMonth)) {

                if (t instanceof Income) {
                    totalIncome += t.getAmount();
                } else if (t instanceof Expense) {
                    totalExpense += t.getAmount();
                }
            }
        }

        // Calculate total savings across all goals
        for (SavingsGoal goal : goals) {
            totalSavings += goal.getSavedAmount();
        }

        double balance = totalIncome - totalExpense;

        System.out.println("\n----- MONTHLY FINANCIAL REPORT -----");
        System.out.println("Month: " + currentMonth);
        System.out.println("Total Income: Rs." + totalIncome);
        System.out.println("Total Expenses: Rs." + totalExpense);
        System.out.println("Remaining Balance: Rs." + balance);
        System.out.println("Total Savings: Rs." + totalSavings);

        if (balance >= 0) {
            System.out.println("Financial Status: Good");
        } else {
            System.out.println("Financial Status: Expenses exceed income");
        }

        System.out.println("------------------------------------");
    }

    // MAIN MENU
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println(" PERSONAL FINANCE MANAGEMENT SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. Set Monthly Budget");
            System.out.println("5. View Budgets");
            System.out.println("6. Create Savings Goal");
            System.out.println("7. Add Savings");
            System.out.println("8. View Savings Goals");
            System.out.println("9. Monthly Financial Report");
            System.out.println("10. View Total Savings");
            System.out.println("0. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addIncome();
                    break;

                case 2:
                    addExpense();
                    break;

                case 3:
                    viewTransactions();
                    break;

                case 4:
                    setBudget();
                    break;

                case 5:
                    viewBudgets();
                    break;

                case 6:
                    createSavingsGoal();
                    break;

                case 7:
                    addToSavings();
                    break;

                case 8:
                    viewGoals();
                    break;

                case 9:
                    monthlyReport();
                    break;

                case 10:
                    totalSavings();
                    break;

                case 0:
                    System.out.println(
                        "Thank you for using Personal Finance System!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
