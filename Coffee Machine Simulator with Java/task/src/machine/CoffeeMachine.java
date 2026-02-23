package machine;

import java.util.Scanner;

public class CoffeeMachine {
    private int water = 400;
    private int milk = 540;
    private int beans = 120;
    private int cups = 9;
    private int money = 550;
    private int coffeesMade = 0;
    private static final int CLEAN_LIMIT = 10;

    public void run(Scanner scanner) {
        boolean first = true;
        while (true) {
            if (!first) {
                System.out.println();
            }
            System.out.println("Write action (buy, fill, take, clean, remaining, exit):");
            first = false;
            String action = scanner.next();
            if ("exit".equals(action)) {
                break;
            }
            handleAction(action, scanner);
        }
    }

    private void handleAction(String action, Scanner scanner) {
        switch (action) {
            case "buy":
                buy(scanner);
                break;
            case "fill":
                fill(scanner);
                break;
            case "take":
                take();
                break;
            case "clean":
                clean();
                break;
            case "remaining":
                printRemaining();
                break;
            default:
                break;
        }
    }

    private void printRemaining() {
        System.out.println("\nThe coffee machine has:");
        System.out.printf("%d ml of water\n", water);
        System.out.printf("%d ml of milk\n", milk);
        System.out.printf("%d g of coffee beans\n", beans);
        System.out.printf("%d disposable cups\n", cups);
        System.out.printf("$%d of money\n", money);
    }

    private void buy(Scanner scanner) {
        if (coffeesMade >= CLEAN_LIMIT) {
            System.out.println("I need cleaning!");
            return;
        }

        System.out.println("\nWhat do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
        String input = scanner.next();
        if ("back".equals(input)) {
            return;
        }

        try {
            int id = Integer.parseInt(input);
            CoffeeType type = CoffeeType.fromId(id);
            if (type != null) {
                makeCoffee(type);
            }
        } catch (NumberFormatException e) {
            // Ignore invalid numeric input
        }
    }

    private void makeCoffee(CoffeeType type) {
        String missingResource = checkResources(type);
        if (missingResource == null) {
            System.out.println("I have enough resources, making you a coffee!");
            water -= type.water;
            milk -= type.milk;
            beans -= type.beans;
            money += type.cost;
            cups--;
            coffeesMade++;
        } else {
            System.out.printf("Sorry, not enough %s!\n", missingResource);
        }
    }

    private String checkResources(CoffeeType type) {
        if (water < type.water) return "water";
        if (milk < type.milk) return "milk";
        if (beans < type.beans) return "coffee beans";
        if (cups < 1) return "disposable cups";
        return null;
    }

    private void fill(Scanner scanner) {
        System.out.println("\nWrite how many ml of water you want to add:");
        water += scanner.nextInt();
        System.out.println("Write how many ml of milk you want to add:");
        milk += scanner.nextInt();
        System.out.println("Write how many grams of coffee beans you want to add:");
        beans += scanner.nextInt();
        System.out.println("Write how many disposable cups you want to add:");
        cups += scanner.nextInt();
    }

    private void take() {
        System.out.println("\nI gave you $" + money);
        money = 0;
    }

    private void clean() {
        System.out.println("I have been cleaned!");
        coffeesMade = 0;
    }
}
