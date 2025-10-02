package if_else;

import java.util.Scanner;

public class Work8 {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%2==0)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}

	}

}
//check whether the given number is divisible by 2  input:8,9    output: Yes,No
//check whether the given number is divisible by 3 input:8,9    output: No,Yes