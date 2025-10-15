package com.codegnan.fundamentals;

import java.util.Scanner;

public class SimpleInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the principle amount :");
		Double P = scanner.nextDouble();
		System.out.println("Enter the Rate of interset :");
		Double R = scanner.nextDouble();
		System.out.println("Enter the Time(years):");
		Double t = scanner.nextDouble();
		Double interest = (P*R*t)/100;
		System.out.println("Interset:"+interest);
		Double total = P+interest; 
		System.out.println("Total amount:"+total);
		scanner.close();
		
		
	}

}
