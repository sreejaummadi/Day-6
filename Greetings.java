package com.codegnan.javafundamentals;

import java.util.Scanner;

public class Greetings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter time in 24hour format ");
		int hour = sc.nextInt();
		String Greeting = (hour>=5&&hour<12)? "Good Morning" :(hour>=12&&hour<17)? "Good AfterNoon" : (hour>=17&&hour<22) ? "Good Evening" :"Good Night";
		
		System.out.println("Time is " +hour+ " ans Wish " +Greeting);
		sc.close();
	}
}