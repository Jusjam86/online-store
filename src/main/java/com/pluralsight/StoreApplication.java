package com.pluralsight;

import java.util.*;
import java.io.*;

public class StoreApplication {

    static Scanner userInput = new Scanner(System.in);
    static ArrayList<Product> products;
    static HashMap<Product, Integer> shoppingCart = new HashMap<>();

    static void main() {

        // this is to make sure all products are loaded before we display the home screen
        products = loadProducts();

        // start the application
        displayHomeScreen();

    }

    static void displayHomeScreen() {

        while(true) {

            System.out.println();
            System.out.println("Welcome to");
            System.out.println("-------------------------------------------");
            System.out.println();
            System.out.println("I) View Shop Inventory");
            System.out.println("C) View Cart");
            System.out.println("X) Exit");
            System.out.println();
            System.out.println("Choose: ");
            String choice = userInput.nextLine().strip().toUpperCase();

            System.out.println();

            switch (choice) {

                case "I":
                    displayProductSearch();
                    break;
                case "C":
                    displayCart();
                    break;
                case "X":
                    System.out.println("Exiting, come back anytime!");
                    // return exits the loop and the method; in this case, this ends the application
                    return;
                default:
                    System.out.println("Invalid Choice, Try again");
            }
        }
    }

    static void displayProductSearch() {

        while(true) {

            System.out.println();
            System.out.println("What would you like to do? ");
            System.out.println("1) Search Product by name");
            System.out.println("2) Search Product by SKU");
            System.out.println("3) View Cart");
            System.out.println("C) Check Out");
            System.out.println("B) Go Back");
            System.out.println();
            System.out.println("Choose: ");
            String choice2 = userInput.nextLine().strip().toUpperCase();

            System.out.println();

            Product product = null;

            switch (choice2) {
                case "1":
                    System.out.println("Enter Product Name: ");
                    String userSearch = userInput.nextLine().strip().toUpperCase();

                    product = findProductByName(userSearch);

                    System.out.printf("%-18s | $%,.2f%n", product.getProductName(), product.getPrice());
                    System.out.println();
                    break;

                case "2":
                    System.out.println("Enter Product SKU: ");
                    String userSearch2 = userInput.nextLine().strip().toUpperCase();

                    product = findProductBySKU(userSearch2);

                    System.out.printf("%-18s | $%,.2f%n", product.getProductName(), product.getPrice());
                    System.out.println();
                    break;

                case "3":
                    displayCart();
                    continue;

                case "C":
                    System.out.println();
                    System.out.println("Thank you for shopping, come back anytime!");

                    // clears hashmap
                    shoppingCart.clear();
                    return;

                case "B":
                    displayHomeScreen();
                    continue;

                default:
                    System.out.println("Invalid Choice, Try again");
            }
            updateCart(product, 1);
        }
    }

    static void displayCart() {

        System.out.println();
        System.out.println("Your Cart");
        System.out.println("---------------------------------");
        System.out.println();

        // hashmap code from Gregor
        for (Map.Entry<Product, Integer> row : shoppingCart.entrySet())
        {
            Product lineItem = row.getKey();
            int quantity = row.getValue();
            System.out.println(lineItem.getProductName() + " x" + quantity + ", " + lineItem.getPrice() + " each");
        }

        while (true)
        {
            // new menu features for the shopping cart
            System.out.println();
            System.out.println("Would you like to do anything with your shopping cart?");
            System.out.println("1) Remove product");
            System.out.println("2) Check out");
            System.out.println("B) Go back");
            System.out.println();


            System.out.print("Make your selection: ");

            String selection2 = userInput.nextLine().toUpperCase().strip();
            switch (selection2)
            {
                case "1":
                    System.out.print("Enter the product you want to remove from your cart: ");
                    String userRemove = userInput.nextLine().strip();

                    // calls Product back into scope using a new string variable
                    Product productToRemove = null;

                    // p is a temporary variable that only exists inside this loop to make the shoppingCart hashmap work
                    for (Product p : shoppingCart.keySet())
                    {
                        if (p.getProductName().equalsIgnoreCase(userRemove)) {
                            productToRemove = p;
                            break;
                        }
                    }

                    if (productToRemove != null)
                    {
                        updateCart(productToRemove, -1);
                        System.out.println("Removed product " + productToRemove.getProductName());
                    }
                    else
                    {
                        System.out.println("Error, product doesn't exist in your cart");
                    }
                    break;

                case "2":
                    System.out.println();
                    System.out.println("Thank you for shopping, come back anytime!");
                    // clears the hashmap
                    shoppingCart.clear();
                    return;

                case "B":
                    displayProductSearch();
                    break;

                default:
                    System.out.println("Error, please try again");
            }
        }
    }

    // helper method that handles adding and removing products from the cart
    static void updateCart(Product product, int productQuantity)
    {
        if (shoppingCart.containsKey(product))
        {
            int newQuantity = shoppingCart.get(product) + productQuantity;

            if (newQuantity <= 0)
            {
                shoppingCart.remove(product);
            }
            else
            {
                shoppingCart.put(product, newQuantity);
            }
        }
        else if (productQuantity > 0)
        {
            shoppingCart.put(product, productQuantity);
        }
    }


    public static Product findProductByName(String productName) {
        for (Product product : products) {

            if(product.getProductName().toLowerCase().contains(productName.toLowerCase())) {
                System.out.println();
                return product;
            }

        }
        return null;
    }

    public static Product findProductBySKU(String productSKU) {

        for (Product product : products) {

            if(product.getSku().toLowerCase().contains(productSKU.toLowerCase())) {
                System.out.println();

                return product;
            }
        }
        return null;
    }

    static ArrayList<Product> loadProducts() {

        // create new ArrayList
        ArrayList<Product> products = new ArrayList<>();

        try (
                FileReader fileReader = new FileReader("data/products.csv");
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                )
        {
            String line;

            bufferedReader.readLine();

            // populate the list
            // load all products from the prodcuts.csv file
            while ((line = bufferedReader.readLine()) != null) {

                String[] columns = line.split("\\|");
                String sku = columns[0];
                String productName = columns[1];
                double price = Double.parseDouble(columns[2]);
                String department = columns[3];

                // product object
                Product product = new Product(sku, productName, price, department);

                // add products into the ArrayList
                products.add(product);

            }

        }
        catch (Exception ex) {
            System.out.println("Error reading file");
            System.out.println(ex.getMessage());
        }
        // return the ArrayList
        return products;
    }

}
