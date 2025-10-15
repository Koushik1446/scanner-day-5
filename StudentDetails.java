package com.codegnan.fundamentals;

import java.util.Scanner;

public class StudentDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the name of student :");
		String name = scanner.next();
		System.out.println("Enter the roll number :");
		int roll  = scanner.nextInt();
		System.out.println("Enter the age :");
		int age  = scanner.nextInt();
		System.out.println("Enter the grade :");
		String grade = scanner.next();
		System.out.println("Name of student :"+name);
		System.out.println("Roll number :"+roll);
		System.out.println("Age :"+age);
		System.out.println("Grade :"+grade);
		scanner.close();
		
	}

}
