package tracknsave_copy;

import java.util.HashMap;

public class Analytics {
    private ExpenseTracker tracker;

    public Analytics(ExpenseTracker tracker) {
        this.tracker = tracker;
    }

    public HashMap<String, Double> analyzeSpending() {
        HashMap<String, Double> spendingByCategory = new HashMap<>();
        for (Expenses expense : tracker.getExpenses()) {
            String categoryName = expense.getCategory().getName();
            spendingByCategory.put(categoryName,
                spendingByCategory.getOrDefault(categoryName, 0.0) + expense.getAmount());
        }
        return spendingByCategory;
    }
}
