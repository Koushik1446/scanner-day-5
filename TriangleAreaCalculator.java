package com.codegnan.fundamentals;

import java.util.Scanner;

public class TriangleAreaCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter the base :");
    Double base = scanner.nextDouble();
    System.out.println("Enter the height :");
    Double height = scanner.nextDouble();
    Double area = 0.5*base*height;
    System.out.println("area of triangle :"+area);
    scanner.close();
	}

}
