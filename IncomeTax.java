package com.codegnan.javafundamentals;

import java.util.Scanner;

public class IncomeTax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee Salary");
		int salary = sc.nextInt();
		double tax = (salary<300000) ? 0.05 : (salary>=300000&&salary<=1000000)? 0.1 : 0.15;
		double totaltaxamount= salary*tax;
		tax = salary>2000000?totaltaxamount+(totaltaxamount * 0.01) : totaltaxamount;
		System.out.println("Employee Salary " +salary+ " taxamount " +tax);
		sc.close();
	}
}