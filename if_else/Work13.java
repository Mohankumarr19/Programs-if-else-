package if_else;

import java.util.Scanner;

public class Work13 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%10==7)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}
		

	}

}
//  check whether the given number is ending with 7
//input:57,109,50701,307   output:yes,no,no,yes  57/10=quotient 5(/)  and remainder 7(%)