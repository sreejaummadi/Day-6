package com.codegnan.javafundamentals;

import java.util.Scanner;

public class StudentGrade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student marks");
		int marks = sc.nextInt();
		char Grade = (marks>=90)? 'O' : (marks>=80) ? 'S' : ( marks>=70) ? 'A' :(marks>=60) ? 'B' : (marks>=50) ? 'C' : (marks>35) ? 'D' :'F';
		System.out.println("Student Grade -- > " + Grade);
		sc.close();

	}

}
