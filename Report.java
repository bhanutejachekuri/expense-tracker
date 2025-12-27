package tracknsave_copy;

import java.util.ArrayList;
import java.util.List;

public class Report {
	public static void generateMonthlyReport(ArrayList<Transaction> transactions) {
	    double income = 0;
	    double expenses = 0;

	    for (Transaction transaction : transactions) {
	        //System.out.println("Transaction Type: " + transaction.getType() + ", Amount: ₹" + transaction.getAmount());
	        if ("Income".equalsIgnoreCase(transaction.getType())) {
	            income += transaction.getAmount();
	        } else if ("Expense".equalsIgnoreCase(transaction.getType())) {
	            expenses += transaction.getAmount();
	        }
	    }

	    double netSavings = income - expenses;

	    System.out.println("Total Income: " + income + "/-");
	    System.out.println("Total Expenses: " + expenses + "/-");
	    System.out.println("Net Savings: " + netSavings + "/-");
	}

}
