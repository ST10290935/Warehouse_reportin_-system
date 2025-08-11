import java.util.Scanner;

public class WarehouseReportingSystem {

    private static final int WEEKS = 4;
    private String[] categories = {"Shoes", "T-Shirts", "Hats"};
    private int[][] stock; // rows = categories, cols = weeks

    public WarehouseReportingSystem() {
        stock = new int[categories.length][WEEKS];
    }

    public void inputStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of items received for each category per week:");

        for (int i = 0; i < categories.length; i++) {
            System.out.println("\nCategory: " + categories[i]);
            for (int week = 0; week < WEEKS; week++) {
                while (true) {
                    System.out.print("  Week " + (week + 1) + ": ");
                    if (scanner.hasNextInt()) {
                        int qty = scanner.nextInt();
                        if (qty >= 0) {
                            stock[i][week] = qty;
                            break;
                        } else {
                            System.out.println("Quantity cannot be negative. Try again.");
                        }
                    } else {
                        System.out.println("Invalid input. Please enter a non-negative integer.");
                        scanner.next(); 
                    }
                }
            }
        }
    }

    public int[] calculateWeeklyTotals() {
        int[] weeklyTotals = new int[WEEKS];
        for (int week = 0; week < WEEKS; week++) {
            int total = 0;
            for (int cat = 0; cat < categories.length; cat++) {
                total += stock[cat][week];
            }
            weeklyTotals[week] = total;
        }
        return weeklyTotals;
    }

    public void generateReport() {
        System.out.println("\n--- Warehouse Stock Report ---");
        System.out.printf("%-15s %5s %5s %5s %5s %7s%n", "Category", "Wk1", "Wk2", "Wk3", "Wk4", "Total");
        System.out.println("----------------------------------------------------");

        for (int i = 0; i < categories.length; i++) {
            int categoryTotal = 0;
            System.out.printf("%-15s", categories[i]);
            for (int week = 0; week < WEEKS; week++) {
                System.out.printf("%5d", stock[i][week]);
                categoryTotal += stock[i][week];
            }
            System.out.printf("%7d%n", categoryTotal);
        }

        int[] weeklyTotals = calculateWeeklyTotals();
        int grandTotal = 0;
        System.out.println("----------------------------------------------------");
        System.out.printf("%-15s", "Weekly Totals");
        for (int total : weeklyTotals) {
            System.out.printf("%5d", total);
            grandTotal += total;
        }
        System.out.printf("%7d%n", grandTotal);
        System.out.println("----------------------------------------------------");
    }

    public static void main(String[] args) {
        WarehouseReportingSystem system = new WarehouseReportingSystem();
        system.inputStock();
        system.generateReport();
    }
}
