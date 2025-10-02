package if_else;

import java.util.Scanner;

public class Work22 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n<0)
		{
			System.out.println(n*-1);      // (-n);  Absolute value
		}
		else
		{
			System.out.println(n);
		}
	}

}
//input:25   -14    
//output:25   14
