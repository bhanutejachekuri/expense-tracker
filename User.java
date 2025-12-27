package tracknsave_copy;

public class User {
    private String username;
    private String password;
    private TransactionHistory transactionHistory;
    private ExpenseTracker expenseTracker;
    private Budget budget; // New Budget field

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.transactionHistory = new TransactionHistory();
        this.expenseTracker = new ExpenseTracker();
        this.budget = new Budget(); // Initialize the budget
    }

    public TransactionHistory getTransactionHistory() {
        return transactionHistory;
    }

    public ExpenseTracker getExpenseTracker() {
        return expenseTracker;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Budget getBudget() {
        return budget;
    }
}
