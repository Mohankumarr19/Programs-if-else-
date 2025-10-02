package if_else;

import java.util.Scanner;

public class Work21 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n<0 && n>100)
		{
			System.out.println("Invalid");
		}
		else if(n>=91)
		{
			System.out.println("A+");
		}
		else if(n>=81)
		{
			System.out.println("A");
		}
		else if(n>=71)
		{
			System.out.println("B+");
		}
		
		else if(n>=61)
		{
			System.out.println("B");       //first condition is filter instead of used two condition we use
		}                                //  one condition if(n>=91 && n<=100);

		else if(n>=51)
		{
			System.out.println("C+");
		}
		else if(n>=35)
		{
			System.out.println("C");
		}
		
		else
		{
			System.out.println("Fail");
		}	
	}

}
