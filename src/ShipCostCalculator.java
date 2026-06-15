import java.util.Scanner;

public class ShipCostCalculator {
    public static void main(String[] args) {

        // declare variables: itemPrice, shippingCost, totalPrice, invalidInput
        Scanner in = new Scanner(System.in);
        double itemPrice = 0;
        double shippingCost = 0;
        double totalPrice = 0;
        String invalidInput = "";

        // prompt user to enter item price
        System.out.print("Enter the price of the item: ");

        // if input is a valid double
        if (in.hasNextDouble()) {
            // read the double
            itemPrice = in.nextDouble();
            in.nextLine();

            // if item price is 100 or more, shipping is free
            if (itemPrice >= 100) {
                shippingCost = 0;
            } else {
                // else shipping is 2% of price
                shippingCost = itemPrice * 0.02;
            }

            // compute total price incl. shipping
            totalPrice = itemPrice + shippingCost;

            // output shipping cost and total price
            System.out.println("Shipping cost: $" + shippingCost);
            System.out.println("Total price: $" + totalPrice);
        } else {
            // else read bad input as string, output error
            invalidInput = in.nextLine();
            System.out.println("Invalid input: " + invalidInput);
            System.out.println("Run the program again and enter a valid amount!");
        }
    }
}