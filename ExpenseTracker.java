package tracknsave_copy;

import java.util.ArrayList;
import java.util.List;

public class ExpenseTracker {
    private ArrayList<Expenses> expenses;

    public ExpenseTracker() {
        this.expenses = new ArrayList<>();
    }

    public void addExpense(Expenses expense) {
        expenses.add(expense);
    }

    public double getTotalIncome() {
        return expenses.stream()
                .filter(expense -> expense.getCategory().getName().equals("Income"))
                .mapToDouble(Expenses::getAmount)
                .sum();
    }

    public double getTotalExpenses() {
        return expenses.stream()
                .filter(expense -> !expense.getCategory().getName().equals("Income"))
                .mapToDouble(Expenses::getAmount)
                .sum();
    }

    public List<Expenses> getExpenses() {
        return expenses;
    }
}