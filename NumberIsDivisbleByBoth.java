package com.codegnan.fundamentals;
import java.util.Scanner;
public class NumberIsDivisbleByBoth {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int number=sc.nextInt();
		//boolean isThree=number%3==0;
		//boolean isFive=number%5==0;
		String result1=number%3==0&&number%5==0?"divisible by both 3 and 5":
		(number%3==0&&number%5!=0)?"divisible by three and not dividible by 5":
			(number%3!=0&&number%5==0)?"divisible by 5 and not divdible by 3":
				"neither 3 nor 5";
		//String result2=number%5==0?"dividible by five":"not divisible by five";
	System.out.println(result1); 
	sc.close();
	}
}
