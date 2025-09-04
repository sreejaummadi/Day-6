package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TaxFareCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Distance Travelled in km");
		double distance  = sc.nextDouble();
		//double fare = (Kilometer<=2) ? 50.0 : (Kilometer>2&&Kilometer<=10)? 15*8 : (Kilometer>10) ? 10*Kilometer : (Kilometer>20)?
		double fare = (distance<=2) ? 50 :(distance<=10)?(50+(distance-2)*15) : 50+(8*15)+((distance-10)*10);
		fare =(distance>20)?fare*0.95:fare;
		System.out.println("Total Fare : " + fare);
		sc.close();
	}
}