package tracknsave_copy;

import java.util.ArrayList;

public class TransactionHistory {
    private ArrayList<Transaction> transactions;

    public TransactionHistory() {
        transactions = new ArrayList<>();
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void displayHistory() {
        for (Transaction transaction : transactions) {
            System.out.println(transaction.toString());
        }
    }

    public double getTotalIncome() {
        double totalIncome = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getType().equalsIgnoreCase("Income")) {
                totalIncome += transaction.getAmount();
            }
        }
        return totalIncome;
    }

    public double getTotalExpense() {
        double totalExpense = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getType().equalsIgnoreCase("expense")) {
                totalExpense += transaction.getAmount();
            }
        }
        return totalExpense;
    }

    public void displayFinancialSummary() {
        double totalIncome = getTotalIncome();
        double totalExpense = getTotalExpense();
        double netBalance = totalIncome - totalExpense;

        System.out.println("\n******** Financial Summary ********");
        System.out.println("Total Income: " + totalIncome + "/-");
        System.out.println("Total Expenses: " + totalExpense + "/-");
        System.out.println("Net Balance: " + netBalance + "/-");
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

}