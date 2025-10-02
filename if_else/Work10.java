package if_else;

import java.util.Scanner;

public class Work10 {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%2==0 && n%3==0 && n%7==0)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}

	}

}
//check whether the given number is divisible by 2,3and 7  input:8,12,42   output:yes,yes,yes   OR Gate(||)
//check whether the given number is divisible by 2,3 and 7   input:8,12,42  output:no,no,yes   AND Gate(&&)

