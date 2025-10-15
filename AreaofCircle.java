package com.codegnan.fundamentals;

import java.util.Scanner;

public class AreaofCircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the value of radius:");
		Double radius = scanner.nextDouble();
		Double pi = 3.142;
		Double area =pi*radius*radius;
		System.out.println("Area of the circle:"+area);
		
	}

}
