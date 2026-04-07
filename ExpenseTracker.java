import java.io.*;
import java.util.*;

class Expense {
    String category;
    double amount;
    String date;

    Expense(String category, double amount, String date) {
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public String toString() {
        return category + "," + amount + "," + date;
    }

    public static Expense fromString(String data) {
        String[] parts = data.split(",");
        return new Expense(parts[0], Double.parseDouble(parts[1]), parts[2]);
    }
}

public class ExpenseTracker {
    static final String FILE_NAME = "expenses.txt";

    public static void addExpense(Scanner sc) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Date (dd-mm-yyyy): ");
            String date = sc.nextLine();

            Expense exp = new Expense(category, amount, date);
            fw.write(exp.toString() + "\n");

            System.out.println("Expense Added Successfully!");
        } catch (IOException e) {
            System.out.println("Error saving expense.");
        }
    }

    public static List<Expense> loadExpenses() {
        List<Expense> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Expense.fromString(line));
            }
        } catch (IOException e) {
            // File may not exist initially
        }

        return list;
    }

    public static void viewExpenses() {
        List<Expense> list = loadExpenses();

        if (list.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n--- All Expenses ---");
        for (Expense e : list) {
            System.out.println("Category: " + e.category +
                    " | Amount: ₹" + e.amount +
                    " | Date: " + e.date);
        }
    }

    public static void showSummary() {
        List<Expense> list = loadExpenses();
        double total = 0;

        Map<String, Double> categoryMap = new HashMap<>();

        for (Expense e : list) {
            total += e.amount;
            categoryMap.put(e.category,
                    categoryMap.getOrDefault(e.category, 0.0) + e.amount);
        }

        System.out.println("\nTotal Spending: ₹" + total);

        System.out.println("\nCategory-wise Spending:");
        for (String cat : categoryMap.keySet()) {
            System.out.println(cat + ": ₹" + categoryMap.get(cat));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Show Summary");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addExpense(sc);
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    showSummary();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}