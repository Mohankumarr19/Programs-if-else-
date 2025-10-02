package if_else;

import java.util.Scanner;

public class Work20 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n>=65 && n<=90)
		{
			System.out.println("uppercase");
		}
		else if(n>=97 && n<=122)
		{
			System.out.println("lowercase");
		}
		else if(n>=48 && n<=57)
		{
			System.out.println("Numeric");
		}
		else
		{
			System.out.println("None of above");
		}
			

	}

}
// uppercase , lowercase, Numeric, None of above  
//if()  if()   if()   else ---------to print both if and else instead of else if

