package com.assignment.productmgmt.app;

import java.util.List;
import java.util.Map;

import com.assignment.productmgmt.model.Product;
import com.assignment.productmgmt.service.ProductService;

public class MainApp {

    public static void main(String[] args) {

        System.out.println("================= PRODUCT MANAGEMENT SYSTEM =================");

        // Step 1: Create ProductService
        ProductService service = new ProductService();

        // Step 2: Add products
        service.addProducts();

        // Step 3: Print original list
        service.printProducts("ORIGINAL PRODUCT LIST", service.getProductList());
        
        System.out.println("---------------------------------------------");
        System.out.println();

        // Step 4: Remove duplicates
        List<Product> uniqueProducts = service.removeDuplicates();
        service.printProducts("After Removing Duplicates (by ID)", uniqueProducts);
        System.out.println();

        // Step 5: Sorting Operations

        // Sort by price
        System.out.println(" --- Sorted by Price (Ascending)  --- ");
        service.sortByPrice(uniqueProducts);
        System.out.println();

        // Sort by rating
        System.out.println(" --- Sorted by Rating (Descending)  --- ");
        service.sortByRating(uniqueProducts);
        System.out.println();

        // Sort by name
        System.out.println("--- Sorted by Name (Alphabetical) ---");
        service.sortByName(uniqueProducts);
        System.out.println();
        
        // Sort by price then rating
        System.out.println("--- Sorted by price then rating ---");
        service.sortByPriceThenRating(uniqueProducts);
        System.out.println();

        // Step 6: Filtering Operations

        // Filter by price
        System.out.println("--- Filter: Price > 5000 ---");
        service.filterByPrice(uniqueProducts,5000);
        System.out.println();

        // Filter by rating
        System.out.println("--- Filter: Rating > 4 ---");
        service.filterByRating(uniqueProducts,4.0);
        System.out.println();

        // Filter by category
        System.out.println("--- Filter: Category = Electronics ---");
        service.filterByCategory(uniqueProducts,"Electronics");
        System.out.println();

        // Step 7: Highest & Lowest products

        Product highestPriced = service.getHighestPricedProduct(uniqueProducts);
        System.out.println("\n------------------------------------------------------------");
        System.out.println("HIGHEST PRICED PRODUCT");
        System.out.println("------------------------------------------------------------");
        System.out.println(highestPriced.getName() + " | " + highestPriced.getPrice());
        System.out.println();

        Product lowestRated = service.getLowestRatedProduct(uniqueProducts);
        System.out.println("\n------------------------------------------------------------");
        System.out.println("LOWEST RATED PRODUCT");
        System.out.println("------------------------------------------------------------");
        System.out.println(lowestRated.getName() + " | " + lowestRated.getRating());
        System.out.println();

        // Step 8: Group by category
        System.out.println("\n------------------------------------------------------------");
        System.out.println("GROUPED BY CATEGORY");
        System.out.println("------------------------------------------------------------");

        Map<String, List<Product>> groupedProducts = service.groupByCategory();
        for (Map.Entry<String, List<Product>> entry : groupedProducts.entrySet()) {

            System.out.print(entry.getKey() + " : ");

            List<Product> products = entry.getValue();

            System.out.print("[");
            for (int i = 0; i < products.size(); i++) {

                System.out.print(products.get(i).getName());

                if (i < products.size() - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
        }

        System.out.println("\n============================================================");
    }
}