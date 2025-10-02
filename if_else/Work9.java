package if_else;

import java.util.Scanner;

public class Work9 {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%2==0 || n%3==0)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}

	}

}
//check whether the given number is divisible by 2 and 3    input:6,9,4,11   output:yes,yes,yes,no  OR Gate(||)
//check whether the given number is divisible by 2 and 3    input:6,9,4,11   output:yes,no,no,no   AND Gate(&&)
