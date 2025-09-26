package com.example;

import com.example.service.impl.ProductService;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        ProductService service = new ProductService();

        while (true) {
            IO.println("\n ====== PRODUCT MANAGEMENT SYSTEM ====== ");

            IO.println("1. Add product");
            IO.println("2. View Product by ID");
            IO.println("3. Update product");
            IO.println("4. Delete products");
            IO.println("5. Display All products");
            IO.println("6. Sort by Name");
            IO.println("7. Sort by Price");
            IO.println("0. Exit System");

            IO.println("Enter your choice: ");

            int choice = sc.nextInt();
            try{
            switch (choice) {

                case 1:
                    System.out.println("Enter product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter product name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter product price: ");
                    double price = sc.nextDouble();
                    service.addProduct(new Product(id, name, price));
                    IO.println("Product added successfully");
                    break;

                case 2:
                    System.out.println("Enter product ID: ");
                    id = sc.nextInt();
                    System.out.println(service.getProduct(id));
                    break;

                case 3:
                    System.out.println("Enter product ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter product New name: ");
                    name = sc.nextLine();
                    System.out.println("Enter product New price: ");
                    price = sc.nextDouble();
                    service.updateProduct(id, name, price);
                    IO.println("Product updated successfully");
                    break;

                case 4:
                    System.out.println("Enter product ID: ");
                    id = sc.nextInt();
                    service.deleteProduct(id);
                    IO.println("Product deleted successfully");
                    break;

                case 5:
                    service.displayAll();
                    break;

                case 6:
                    service.sortByName();
                    break;

                case 7:
                    service.sortByPrice();
                    break;

                case 0:
                    IO.println("Exit system.....");
                    sc.close();
                    System.exit(0);

                default:
                    IO.println("Invalid choice !! ");
                }

            }

            catch (Exception e){
                IO.println("Error !!" + e.getMessage());
            }
        }

    }
}
