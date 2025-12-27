package tracknsave_copy;

public class Expenses {
    private double amount;
    private Category category;

    public Expenses(double amount, Category category) {
        this.amount = amount;
        this.category = category;
    }

    public double getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }
}