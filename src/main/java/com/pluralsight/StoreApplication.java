package com.pluralsight;

import java.util.*;
import java.io.*;

public class StoreApplication {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Products> products;
    static ArrayList<Products> shoppingCart;

    static void main() {

        // this is to make sure all products are loaded before we display the home screen
        products = loadProducts();

        // start the application
        displayHomeScreen();

    }

    static void displayHomeScreen() {

        while(true) {

            System.out.println();
            System.out.println("Welcome to the Store Application");
            System.out.println("-------------------------------------------");
            System.out.println();
            System.out.println("I) View Shop Inventory");
            System.out.println("C) View Cart");
            System.out.println("X) Exit");
            System.out.println("Make a selection: ");
            String choice = input.nextLine().strip().toUpperCase();

            System.out.println();

            switch (choice) {

                case "I":
                    System.out.println("Product Search Screen");
                    break;
                case "C":
                    System.out.println("Cart Screen");
                    break;
                case "X":
                    System.out.println("Exit");
                    // return exits the loop and the method; in this case, this ends the application
                    return;
                default:
                    System.out.println("Invalid Choice, Try again");
            }
        }
    }

    static ArrayList<Products> loadProducts() {

        // create new ArrayList
        ArrayList<Products> products = new ArrayList<>();

        // populate the list
        // load all products from the prodcuts.csv file

        // return the ArrayList
        return products;
    }

}
