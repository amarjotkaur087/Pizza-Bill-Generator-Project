import java.util.Scanner;

public class PizzaBillGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pizzaType;
        boolean extraCheese = false;
        boolean extraToppings = false;
        boolean takeAway = false;
        double totalBill = 0.0;

        System.out.println("Welcome to PizzaHunt!");
        System.out.println("Select the type of pizza:");
        System.out.println("1. Veg Pizza - $8.00");
        System.out.println("2. Non-Veg Pizza - $10.00");
        System.out.println("3. Delux Veg Pizza - $12.00 (Extra cheese & toppings included)");
        System.out.println("4. Delux Non-Veg Pizza - $15.00 (Extra cheese & toppings included)");
        System.out.println("5. Makhani Pizza - $20.00");
        System.out.print("Enter your choice (1-5): ");
        pizzaType = scanner.nextInt();

        switch (pizzaType) {
            case 1:
                totalBill += 8.00;
                break;
            case 2:
                totalBill += 10.00;
                break;
            case 3:
                totalBill += 12.00; // Delux Veg Pizza
                break;
            case 4:
                totalBill += 15.00; // Delux Non-Veg Pizza
                break;
            case 5:
                totalBill += 20.00;  //Makhani Pizza
                break;
            default:
                System.out.println("Invalid choice. Please restart the application.");
                return;
        }

        // Ask for extra cheese and toppings if not a deluxe pizza
        if (pizzaType == 1 || pizzaType == 2) {
            System.out.print("Do you want extra cheese? (yes/no): ");
            String cheeseResponse = scanner.next();
            extraCheese = cheeseResponse.equalsIgnoreCase("yes");
            if (extraCheese) {
                totalBill += 1.50; // Extra cheese charge
            }

            System.out.print("Do you want extra toppings? (yes/no): ");
            String toppingsResponse = scanner.next();
            extraToppings = toppingsResponse.equalsIgnoreCase("yes");
            if (extraToppings) {
                totalBill += 1.50; // Extra toppings charge
            }
        }

        // Ask for take away option
        System.out.print("Do you want to opt for take away? (yes/no): ");
        String takeAwayResponse = scanner.next();
        takeAway = takeAwayResponse.equalsIgnoreCase("yes");
        if (takeAway) {
            totalBill += 2.00; // Packaging charges
        }

        // Generate the bill
        System.out.println("\n--- Bill Summary ---");
        System.out.printf("Total Bill: $%.2f\n", totalBill);
        if (extraCheese) {
            System.out.println("Extra Cheese: $1.50");
        }
        if (extraToppings) {
            System.out.println("Extra Toppings: $1.50");
        }
        if (takeAway) {
            System.out.println("Packaging Charges: $2.00");
        }
        System.out.println("---------------------");
        System.out.println("Thank you for ordering at PizzaHunt!");

        scanner.close();
    }
}
