package if_else;

import java.util.Scanner;

public class Work16 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n >= 100 && n <= 999)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}
	}

}
// program to check two digits range operation  (n >= 10 && n <= 99)
//program to check three digits range operation  (n >= 100 && n <= 999 )
//program to check four digits range operation  (n >= 1000 && n <= 9999)


