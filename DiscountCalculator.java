package com.codegnan.fundamentals;
import java.util.Scanner;
public class DiscountCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the bill amount");
		double billAmount=sc.nextDouble();
		double finalBillAmount=billAmount>=100?(80*billAmount)/100:(billAmount>=50&&billAmount<=100)?billAmount-(billAmount*1/10):billAmount;
		System.out.println(finalBillAmount);
		sc.close();

	}

}
