package com.codegnan.fundamentals;
import java.util.Scanner;
public class TaxiFare {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no.of kilometers");
		double kilometer=sc.nextDouble();
		double fare1=kilometer<=2?50:(kilometer<=10)?(50+(kilometer-2)*15):50+(8*15)+(kilometer-10)*10;
		double fare2=kilometer>=20?fare1-(fare1*0.05):fare1;
		System.out.println(fare1+ " " +fare2);
		sc.close();
		
		
		
	}

}
