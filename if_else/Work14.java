package if_else;

import java.util.Scanner;

public class Work14 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%100==53)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}
	}

}
//check whether the given number is ending with 53
//input:1011,10532,1453,153   output:no,no,yes,yes  1453/100=quotient 14(/)  and remainder 53(%)
