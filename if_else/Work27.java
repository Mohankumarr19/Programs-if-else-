package if_else;

import java.util.Scanner;

public class Work27 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		int c=scan.nextInt();
		if(a >= b && a >= c)
		{
			System.out.println(a);
		}
		else if(b >= a && b >= c)
		{
			System.out.println(b);
		}
		else
		{
			System.out.println(c);
		}
		
	}

}
// Largest of three numbers  10,20,30
// Smallest of three numbers we change the operator ( <= lessthan equal)
