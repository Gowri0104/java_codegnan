package com.codegnan.fundamentals;
import java.util.Scanner;
public class IncomeTax {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		System.out.println("Enter the income");
		double income=sc.nextDouble();
		double result1=income<=300000?(income*0.05):(income<=1000000)?(income*0.10):income>1000000?(income*0.15):income;
		double result2=income>2000000?(result1*0.99):result1;
		System.out.println("The tax to pay"+result1+ " " +result2);
		sc.close();
		
		
	}

}
