package com.codegnan.fundamentals;

import java.util.Scanner;

public class SimpleIntrest {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Amount");
		int principle=sc.nextInt();
		System.out.println("Enter time period");
		int time=sc.nextInt();
		System.out.println("Enter rate of intrest");
		float rateOfIntrest=sc.nextInt();
		double simpleIntrest=principle*time*rateOfIntrest/100;
		System.out.println("Simple intrest is:"+simpleIntrest);
		sc.close();

	}

}
