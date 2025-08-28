package com.codegnan.fundamentals;
import java.util.Scanner;
public class CinemaTicketPrice {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no.of tickets");
		int noOfTickets=sc.nextInt();
		System.out.println("Enter the tickets age");
		int age=sc.nextInt();
		System.out.println("Is weekend?(true/false):");
		boolean isWeekend=sc.nextBoolean();
		
		
		double basePrice=150;
		double price=age<=12?(150-(150*0.50))*noOfTickets:(age>=60)?(basePrice-(basePrice*0.30))*noOfTickets:basePrice*noOfTickets;
		price=isWeekend? (basePrice+50)*noOfTickets:price;
		System.out.println("final price is:"+price);
		sc.close();
		
	}

}
