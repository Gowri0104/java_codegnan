package com.codegnan.fundamentals;
import java.util.Scanner;
public class ShoppingDiscount {
	
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the bill amount");
			double billAmount=sc.nextDouble();
			double finalBill=billAmount>=5000?billAmount-(billAmount*0.20):(billAmount>=2000)?billAmount-(billAmount*0.10):(billAmount>=1000)?billAmount-(billAmount*0.05):billAmount;
			System.out.println(finalBill);
			sc.close();
}
}
