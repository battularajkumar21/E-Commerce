package com.assignment.productmgmt.comparator;

import java.util.Comparator;

import com.assignment.productmgmt.model.Product;

public class PriceComparator implements Comparator<Product>{

	@Override
	public int compare(Product p1, Product p2) {
		int pricecomparison=Double.compare(p1.getPrice(), p2.getPrice());
		if(pricecomparison==0)
		{
			return Double.compare(p1.getRating(), p2.getRating());
		}
		return pricecomparison;
	}

}