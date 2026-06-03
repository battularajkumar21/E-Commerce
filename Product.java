package com.assignment.productmgmt.model;

public class Product implements Comparable<Product> {
	private int id;
	private String name;
	private double price;
	private double rating;
	private String category;
	
	public Product(int id, String name, double price, double rating, String category) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.rating = rating;
		this.category = category;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	@Override
	public String toString() {
		return id+" | "+name+" | "+price+" | "+rating+" | "+category;
	}
	
	public int hashCode()
	   {
		   return id;
	   }
	   
    public boolean equals(Object obj)
	   {
		   Product p=(Product)obj;
		   return p.id==this.id;
	   }
	@Override
	public int compareTo(Product p) {
		
		return Double.compare(p.price, this.price);
	}
	
}
