package if_else;

import java.util.Scanner;

public class Work18 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n >= 'A' && n <= 'Z')
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}
		

	}

}
//check with number with range ASCII value [A-Z]=65 to 90  uppercase
//check with number with range ASCII value [a-z]=97 to 122 lowercase
//check with number with range ASCII value ['0'- '9']=48 to 57 numbers
