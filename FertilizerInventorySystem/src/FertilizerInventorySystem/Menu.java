package FertilizerInventorySystem;

import java.util.Scanner;

public class Menu {

    Inventory inventory = new Inventory();
    Scanner sc = new Scanner(System.in);

    public void showMenu() {

        while (true) {

            System.out.println("\n---- Fertilizer Inventory Management ----");
            System.out.println("1. Add Fertilizer");
            System.out.println("2. View Fertilizers");
            System.out.println("3. Delete Fertilizer");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Fertilizer ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Fertilizer Name: ");
                    String name = sc.next();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    Fertilizer f = new Fertilizer(id, name, qty, price);
                    inventory.addFertilizer(f);
                    break;

                case 2:
                    inventory.viewFertilizers();
                    break;

                case 3:
                    System.out.print("Enter Fertilizer ID to Delete: ");
                    int deleteId = sc.nextInt();
                    inventory.deleteFertilizer(deleteId);
                    break;

                case 4:
                    System.out.println("Exiting System...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}