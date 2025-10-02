package if_else;

import java.util.Scanner;

public class Work11 {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%2==0 && n%5==0 && n%10==0)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}

	}

}
//check whether the given number is divisible by 2,5and 10  input:8,15,60  output:yes,yes,yes   OR Gate(||)
//check whether the given number is divisible by 2,5 and10   input:8,15,60  output:no,no,yes   AND Gate(&&)

// Insted of this use(n%10==0)