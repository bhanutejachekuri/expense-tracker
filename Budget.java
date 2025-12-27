package tracknsave_copy;

import java.util.HashMap;
import java.util.Map;

public class Budget {
    private HashMap<Category, Double> categoryBudgets = new HashMap<>();

    public boolean isBudgetExceeded(Category category, double amount) {
        Double categoryBudget = this.getCategoryBudget(category);

        if (categoryBudget == null || categoryBudget == 0.0) {
            System.out.println("No budget set for category: " + category.getName());
            return false;
        }

        if (amount > categoryBudget) {
            System.out.println("Warning: " + category.getName() + " budget exceeded by ₹" + (amount - categoryBudget));
            return true;
        }

        return false;
    }

    public void setBudget(Category category, double amount) {
        categoryBudgets.put(category, amount);
        System.out.println("Budget set for " + category.getName() + ": ₹" + amount);
    }

    public Double getBudget(Category category) {
        return categoryBudgets.get(category);
    }

    public double getCategoryBudget(Category category) {
        return categoryBudgets.getOrDefault(category, 0.0);
    }

    public void displayAllBudgets() {
        for (Map.Entry<Category, Double> entry : categoryBudgets.entrySet()) {
            System.out.println(entry.getKey().getName() + ": " + entry.getValue() + "/-");
        }
    }
}
