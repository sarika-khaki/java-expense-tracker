import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String title;
    double amount;
    String category;

    Expense(String title, double amount, String category) {
        this.title = title;
        this.amount = amount;
        this.category = category;
    }
}

public class ExpenseTracker {
    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Edit Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Total Expense");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addExpense(); break;
                case 2: viewExpenses(); break;
                case 3: editExpense(); break;
                case 4: deleteExpense(); break;
                case 5: totalExpense(); break;
                case 6:
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addExpense() {
        System.out.print("Enter title: ");
        String title = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        expenses.add(new Expense(title, amount, category));
        System.out.println("Expense added successfully!");
    }

    static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);
            System.out.println((i + 1) + ". " + e.title + " - Rs." + e.amount + " (" + e.category + ")");
        }
    }

    static void editExpense() {
        viewExpenses();
        if (expenses.isEmpty()) return;

        System.out.print("Enter expense number to edit: ");
        int index = sc.nextInt() - 1;
        sc.nextLine();

        if (index < 0 || index >= expenses.size()) {
            System.out.println("Invalid number!");
            return;
        }

        System.out.print("Enter new title: ");
        expenses.get(index).title = sc.nextLine();

        System.out.print("Enter new amount: ");
        expenses.get(index).amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter new category: ");
        expenses.get(index).category = sc.nextLine();

        System.out.println("Expense updated successfully!");
    }

    static void deleteExpense() {
        viewExpenses();
        if (expenses.isEmpty()) return;

        System.out.print("Enter expense number to delete: ");
        int index = sc.nextInt() - 1;

        if (index < 0 || index >= expenses.size()) {
            System.out.println("Invalid number!");
            return;
        }

        expenses.remove(index);
        System.out.println("Expense deleted successfully!");
    }

    static void totalExpense() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }
        System.out.println("Total Expense: Rs." + total);
    }
}
