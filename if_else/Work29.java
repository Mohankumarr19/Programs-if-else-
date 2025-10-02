package if_else;

import java.util.Scanner;

public class Work29 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		System.out.println("Before swapping");
		System.out.println(a);
		System.out.println(b);
		
		int temp=0;
		temp=a;
		a=b;
		b=temp;
		System.out.println("After swapping");
		System.out.println(a);
		System.out.println(b);
	}

}
//Swapping two numbers using temparory variable its one method
//Swapping two numbers without using temp variable
//a=a+b;
//b=a-b;
//a=a-b;
