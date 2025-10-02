package if_else;

import java.util.Scanner;

public class Work12 {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%10==0)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}

	}

}
//check whether the given number is ending with 0(ZERO) input:5703,100201,7630  output:no,no,yes