package if_else;

import java.util.Scanner;

public class Work23 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int res;
		res=((n<0) ? -n : n);
		System.out.println(res);

	}

}
//using ternary operator =(condition) ? true :  false     it allows only boolean value
//System.out.println((n<0) ? -n : n);