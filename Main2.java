package tracknsave_copy;

import java.util.ArrayList;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        UserManager userManager = new UserManager();
        ArrayList<User> users = new ArrayList<>();

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n******** Welcome to TracknSave ********");
            System.out.println("Please select an option:");
            System.out.println("1. Log in as Existing User");
            System.out.println("2. Register a New User");
            System.out.println("3. Exit");
            System.out.print("Your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter username: ");
                    String username = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();

                    User user = userManager.loginUser(username, password);
                    if (user != null) {
                        userMenu(scanner, user);
                    } else {
                        System.out.println("Invalid credentials. Please try again.");
                    }
                    break;

                case 2:
                    System.out.print("Enter new username: ");
                    String newUsername = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String newPassword = scanner.nextLine();
                    System.out.print("Enter phone number: ");
                    String phoneNumber = scanner.nextLine();
                    System.out.print("Enter email address: ");
                    String email = scanner.nextLine();

                    User newUser = userManager.registerUser(newUsername, newPassword, phoneNumber, email);
                    if (newUser != null) {
                        users.add(newUser);
                        System.out.println("User registered successfully!\n");
                        System.out.println();
                    }
                    break;

                case 3:
                    isRunning = false;
                    System.out.println("Thank you for using our Personal Expense Tracker. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }

        scanner.close();
    }

    private static void userMenu(Scanner scanner, User user) {
        TransactionHistory transactionHistory = user.getTransactionHistory();
        ExpenseTracker tracker = user.getExpenseTracker();

        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n******** " + user.getUsername() + "'s Expense Tracker ********");
            System.out.println("Please select an option:");
            System.out.println("1. Add Expense");
            System.out.println("2. Add Income");
            System.out.println("3. View Monthly Report");
            System.out.println("4. View Transaction History");
            System.out.println("5. Set/View Budget");
            System.out.println("6. View All Categories");
            System.out.println("7. Convert Currency");
            System.out.println("8. Log Out");
            System.out.print("Your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
            	case 1:
            		addExpense(scanner, tracker, transactionHistory, user.getBudget());
            		break;
                case 2:
                    addIncome(scanner, transactionHistory);
                    break;
                case 3:
                    Report.generateMonthlyReport(transactionHistory.getTransactions());
                    System.out.println();
                    break;
                case 4:
                    viewTransactionHistory(transactionHistory);
                    System.out.println();
                    break;
                case 5:
                    setOrViewBudget(scanner, user.getBudget());
                    System.out.println();
                    break;
                case 6:
                    viewAllCategories();
                    System.out.println();
                    break;
                case 7:
                    convertCurrency(scanner);
                    System.out.println();
                    break;
                case 8:
                    isRunning = false;
                    System.out.println("Logging out...\n");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }
    }


    private static void addExpense(Scanner scanner, ExpenseTracker tracker, TransactionHistory transactionHistory, Budget budget) {
        System.out.println("** Add Expense **");
        System.out.println("Enter '0' at any prompt to return to the main menu.");

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        if (amount == 0) return; // If 0, return to the menu
        scanner.nextLine();

        // Get the list of categories
        ArrayList<Category> categories = getCategories();
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i).getName());
        }

        System.out.print("Enter category number from above list: ");
        int categoryChoice = scanner.nextInt();
        if (categoryChoice == 0) return; // If 0, return to the menu
        if (categoryChoice < 1 || categoryChoice > categories.size()) {
            System.out.println("Invalid category. Please choose a valid number.\n");
            return;
        }

        Category selectedCategory = categories.get(categoryChoice - 1);
        scanner.nextLine();

        Expenses expense = new Expenses(amount, selectedCategory);

        if (budget.isBudgetExceeded(selectedCategory, amount)) {
            System.out.println("Warning: The expense of " + amount + "/- for the " + selectedCategory.getName() + " category exceeds the current budget.");
        }

        tracker.addExpense(expense);
        transactionHistory.addTransaction(new Transaction(amount, "expense", selectedCategory.getName()));
        System.out.println("Expense added successfully!\n");
        System.out.println();
    }

    private static void addIncome(Scanner scanner, TransactionHistory transactionHistory) {
        System.out.println("** Add Income **");
        System.out.println("Enter '0' at any prompt to return to the main menu.");
        
        System.out.print("Enter income amount: ");
        double incomeAmount = scanner.nextDouble();
        if (incomeAmount == 0) return;
        scanner.nextLine();

        System.out.print("Enter description (e.g., Salary, Freelance, Gift): ");
        String incomeDescription = scanner.nextLine();
        transactionHistory.addTransaction(new Transaction(incomeAmount, "Income", incomeDescription));
        System.out.println("Income added successfully!\n");
    }

    private static void viewTransactionHistory(TransactionHistory transactionHistory) {
        System.out.println("** Transaction History **");
        transactionHistory.displayHistory();
    }

    private static void setOrViewBudget(Scanner scanner, Budget budget) {
        System.out.println("** Set/View Budget **");
        System.out.println("Enter '0' at any prompt to return to the main menu.");
        
        System.out.println("Choose an option:");
        System.out.println("1. Set a budget for a specific category");
        System.out.println("2. View all budgets");
        System.out.print("Your choice: ");
        int option = scanner.nextInt();
        scanner.nextLine();
        
        if (option == 1) {
            // Display all categories
            ArrayList<Category> categories = getCategories();
            for (int i = 0; i < categories.size(); i++) {
                System.out.println((i + 1) + ". " + categories.get(i).getName());
            }
            
            System.out.print("Select category number to set budget: ");
            int categoryChoice = scanner.nextInt();
            scanner.nextLine();
            
            if (categoryChoice == 0) return;
            if (categoryChoice < 1 || categoryChoice > categories.size()) {
                System.out.println("Invalid category. Please choose a valid number.\n");
                return;
            }
            
            Category selectedCategory = categories.get(categoryChoice - 1);
            
            System.out.print("Enter budget amount for " + selectedCategory.getName() + " (/-), or enter '0' to skip: ");
            double budgetAmount = scanner.nextDouble();
            scanner.nextLine();
            
            if (budgetAmount == 0) {
                System.out.println("No budget set for " + selectedCategory.getName() + ".\n");
            } else {
                budget.setBudget(selectedCategory, budgetAmount);
                System.out.println("Budget set successfully for " + selectedCategory.getName() + " (" + budgetAmount + "/-).\n");
            }
        } else if (option == 2) {
            // View all budgets
            System.out.println("** Current Budgets **");
            budget.displayAllBudgets();
            System.out.println();
        } else {
            System.out.println("Invalid choice. Please try again.\n");
        }
    }


    private static void viewAllCategories() {
        System.out.println("** All Categories **");
        ArrayList<Category> categories = getCategories();
        for (Category category : categories) {
            System.out.println("- " + category.getName());
        }
    }

    private static void convertCurrency(Scanner scanner) {
        double exchangeRate = CurrencyConverter.getExchangeRateFromUser();
        
        CurrencyConverter converter = new CurrencyConverter(exchangeRate);

        System.out.print("Enter amount to convert: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        double convertedAmount = converter.convertToCurrency(amount);
        System.out.println("Converted amount: " + convertedAmount + "/-\n");
        System.out.println();
    }

    private static ArrayList<Category> getCategories() {
        ArrayList<Category> categories = new ArrayList<>();
        categories.add(new Category("Food"));
        categories.add(new Category("Transport"));
        categories.add(new Category("Rent"));
        categories.add(new Category("Entertainment"));
        categories.add(new Category("Shopping"));
        categories.add(new Category("Utilities"));
        categories.add(new Category("Health"));
        categories.add(new Category("Education"));
        return categories;
    }
}