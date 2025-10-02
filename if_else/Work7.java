package if_else;

import java.util.Scanner;

public class Work7 {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%2==0)
		{
			System.out.println("even");
		}
		else
		{
			System.out.println("odd");
		}
	}

}
// check the number is even or odd(n%2==0  || n%3==0)