package com.codegnan.fundamentals;
import java.util.Scanner;
public class Area_of_circle {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Radius \n");
		int radius=scanner.nextInt();
		int area=(int)((float)22/7 * radius * radius);
		System.out.println("area of circle is:"+area);
		scanner.close();
		

	}

}
