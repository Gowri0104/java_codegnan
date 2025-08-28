package com.codegnan.fundamentals;
import java.util.Scanner;
public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no.of units");
		double units=sc.nextDouble();
		double bill1=units<100?5*units:units<300?(100*5)+((units-100)*7):(100*5)+((units-100)*7)+(units-300)*10;
		double bill2=bill1>2000?bill1-(bill1*0.10):bill1;
		System.out.println("the bill amount is"+bill1+ " "+bill2);
		sc.close();

	}

}
