package com.assignment.productmgmt.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.assignment.productmgmt.comparator.NameComparator;
import com.assignment.productmgmt.comparator.PriceComparator;
import com.assignment.productmgmt.comparator.RatingComparator;
import com.assignment.productmgmt.model.Product;

public class ProductService {

    private List<Product> productList;

    // Constructor
    public ProductService() {
        productList = new ArrayList<>();
    }

    // Add products
    public void addProducts() {

        productList.add(new Product(1, "Phone", 10000, 4.5, "Electronics"));
        productList.add(new Product(2, "Laptop", 80000, 4.8, "Electronics"));
        productList.add(new Product(3, "Shoes", 2000, 4.2, "Fashion"));
        productList.add(new Product(4, "Watch", 5000, 3.9, "Accessories"));
        productList.add(new Product(5, "Headphones", 1500, 4.1, "Electronics"));
        productList.add(new Product(1, "Phone Dup", 10000, 4.5, "Electronics"));
        productList.add(new Product(6, "T-Shirt", 700, 3.5, "Fashion"));
        productList.add(new Product(7, "Tablet", 30000, 4.6, "Electronics"));
        productList.add(new Product(8, "Bag", 1200, 4.0, "Accessories"));
    }
 // Get all products
    public List<Product> getProductList() {
        return productList;
    }

    // Print products
    public void printProducts(String title, List<Product> list) {

        System.out.println("--------"+title+"-----------");

        System.out.println("ID | Name | Price | Rate | Category ");

        for (Product product : list) {
            System.out.println(product);
        }
        
    }

    // Remove duplicates using Set
    public List<Product> removeDuplicates() {

        Set<Product> uniqueProducts = new LinkedHashSet<>(productList);
        return new ArrayList<>(uniqueProducts);
    }

    // Sort by price using Comparable
    public void sortByPrice(List<Product> list) {
        List<Product> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList);
        Collections.reverse(sortedList);
        for(Product product:sortedList)
        {
        	System.out.println(product.getName()+" | "+product.getPrice());
        }
    }

    // Sort by rating descending
    public void sortByRating(List<Product> list) {

        List<Product> sortedList = new ArrayList<>(list);
        sortedList.sort(new RatingComparator().reversed());
        for(Product product:sortedList)
        {
        	System.out.println(product.getName()+" | "+product.getRating());
        }
    }
    // Sort by name alphabetical
    public void sortByName(List<Product> list) {

        List<Product> sortedList = new ArrayList<>(list);
        sortedList.sort(new NameComparator());
        for(Product product:sortedList)
        {
        	System.out.println(product.getName());
        }
    }

    // Sort by price then rating
    public void sortByPriceThenRating(List<Product> list) {

        List<Product> sortedList = new ArrayList<>(list);
        sortedList.sort(new PriceComparator());
        for(Product product:sortedList)
        {
        	System.out.println(product.getPrice());
        }
    }

    // Filter by price greater than given value
    public void filterByPrice(List<Product> list,double price) {

        for (Product product : list) {
            if (product.getPrice() > price) {
                System.out.println(product.getPrice());
            }
        }

    }

    // Filter by rating greater than given value
    public void filterByRating(List<Product> list,double rating) {

    	for (Product product : list) {
            if (product.getRating() > rating) {
                System.out.println(product.getRating());
            }
        }

    }
   // Filter by category
    public void filterByCategory(List<Product> list,String category) {

        for (Product product : list) {
            if (product.getCategory().equalsIgnoreCase(category)) {
                System.out.println(product.getName());
            }
        }

    }

    // Highest priced product
    public Product getHighestPricedProduct(List<Product> list) {
    	    Product highest = list.get(0);
    	    for (Product p : list) {
    	        if (p.getPrice() > highest.getPrice()) {
    	            highest = p;
    	        }
    	    }
    	    return highest;
    }

    // Lowest rated product
    public Product getLowestRatedProduct(List<Product> list) {
    	 if (list == null || list.isEmpty()) {
    	        return null;
    	    }

    	    Product highest = list.get(0);
    	    for (Product p : list) {
    	        if (p.getPrice() > highest.getPrice()) {
    	            highest = p;
    	        }
    	    }
    	    return highest;
    }

    // Group products by category
    public Map<String, List<Product>> groupByCategory() {

        Map<String, List<Product>> categoryMap = new HashMap<>();

        for (Product product : productList) {

            String category = product.getCategory();

            categoryMap.putIfAbsent(category, new ArrayList<>());
            categoryMap.get(category).add(product);
        }

        return categoryMap;
    }
}