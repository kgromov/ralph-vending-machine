package org.kgromov;

import java.util.Scanner;

public class Application {
    private static final VendingMachine machine = new VendingMachine();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Welcome banner
        System.out.println("\033[30m==========================================");
        System.out.println("\033[36m         RALPH VENDING MACHINE           ");
        System.out.println("\033[37m==========================================");
        System.out.println();

        // Main menu loop
        while (true) {
            showMenu();
            processChoice();
        }
    }

    private static void showMenu() {
        System.out.println("\033[36m1. View Products");
        System.out.println("2. Insert Money");
        System.out.println("3. Check Balance");
        System.out.println("4. Purchase");
        System.out.println("5. Get Change");
        System.out.println("6. Exit");
        System.out.println("\033[37mPlease choose your option: ");
    }

    private static void processChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            MenuOption option = MenuOption.fromNumber(choice);
            if (option == null) {
                System.out.println("Invalid option. Please try again.");
                return;
            }

            switch (option) {
                case VIEW_PRODUCTS:
                    viewProducts();
                    break;
                case INSERT_MONEY:
                    insertMoney();
                    break;
                case CHECK_BALANCE:
                    checkBalance();
                    break;
                case PURCHASE:
                    purchase();
                    break;
                case GET_CHANGE:
                    getChange();
                    break;
                case EXIT:
                    scanner.close();
                    System.out.println("Thank you for using Ralph Vending Machine! Goodbye!");
                    System.exit(0);
                    break;
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a number 1-6.");
            scanner.nextLine(); // clear invalid input
        }
    }

    private static void viewProducts() {
        System.out.println("\033[37m\n==========================================");
        System.out.println("              PRODUCT LIST               ");
        System.out.println("==========================================");
        System.out.println("#  Product Name      Price   In Stock");
        System.out.println("==========================================");

        int index = 1;
        for (Slot slot : machine.getSlots()) {
            Product product = slot.getProduct();
            String stockStatus = slot.isInStock() ? "Yes" : "No";
            System.out.printf("%d  %-15s $%.2f    %s\n",
                index,
                product.getDisplayName(),
                product.getPrice(),
                stockStatus);
            index++;
        }
        System.out.println("==========================================\n");
    }

    private static void insertMoney() {
        System.out.print("\033[37mEnter amount to insert: $");
        try {
            double amount = scanner.nextDouble();
            if (amount <= 0) {
                System.out.println("Amount must be positive.");
                return;
            }
            machine.insertMoney(amount);
            System.out.println("Added $" + String.format("%.2f", amount) + " to balance.");
        } catch (Exception e) {
            System.out.println("Invalid amount. Please enter a number.");
            scanner.nextLine();
        }
    }

    private static void checkBalance() {
        double balance = machine.getBalance();
        System.out.println("\033[37mCurrent balance: $" + String.format("%.2f", balance));
    }

    private static void purchase() {
        System.out.print("\033[37mEnter product number to purchase: ");
        try {
            int productIndex = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (productIndex < 1 || productIndex > machine.getSlots().size()) {
                System.out.println("Invalid product number.");
                return;
            }

            Slot slot = machine.getSlots().get(productIndex - 1);
            Product product = slot.getProduct();

            // Check if product is in stock
            if (!slot.isInStock()) {
                System.out.println("Sorry, " + product.getDisplayName() + " is out of stock.");
                return;
            }

            // Check if user has sufficient funds
            double balance = machine.getBalance();
            if (balance < product.getPrice()) {
                double needed = product.getPrice() - balance;
                System.out.println("Insufficient funds. Need $" + String.format("%.2f", needed) + " more.");
                return;
            }

            // Perform purchase
            PurchaseResult result = machine.purchase(product);
            if (result instanceof PurchaseResult.Success success) {
                System.out.println("Success! Enjoy your " + success.product().getDisplayName() + "!");
            } else if (result instanceof PurchaseResult.InsufficientFunds insufficientFunds) {
                System.out.println("Insufficient funds. Need $" + String.format("%.2f", insufficientFunds.amountNeeded()) + " more.");
            } else if (result instanceof PurchaseResult.OutOfStock outOfStock) {
                System.out.println("Sorry, " + outOfStock.product().getDisplayName() + " is out of stock.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine();
        }
    }

    private static void getChange() {
        double change = machine.collectChange();
        if (change > 0) {
            System.out.println("Returning $" + String.format("%.2f", change) + " in change.");
        } else {
            System.out.println("No change to return.");
        }
    }
}