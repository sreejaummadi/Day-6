package com.codegnan.javafundamentals;

import java.util.Scanner;

public class DiscountCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Purchase amount : ");
		double purchaseamount = sc.nextDouble();
		double discount = (purchaseamount>=100) ? 0.2 : (purchaseamount>=50)?0.1:0.0;
		double discountamount = purchaseamount*discount;
		double remainingAmount = purchaseamount-discountamount;
		double percentDiscount = discount*100;
		System.out.println("Amount after applying "+percentDiscount+"%discount" + remainingAmount);
		System.out.println("Discount Applied :"+discountamount);
		sc.close();
	}
}
