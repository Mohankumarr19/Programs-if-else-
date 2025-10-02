package if_else;

import java.util.Scanner;

public class Work24 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%3==0 && n%5==0)    //if(n%15==0)  multiple of 15    15,30,45,60.........
		{
			System.out.println("BTM");
		}

		else if(n%5==0)
		{
			System.out.println("Academy");            //3----TAP
			                                          //5----Academy
			                                          //3 and 5-----BTM
		}
		else if(n%3==0)
		{
			System.out.println("TAP");
		}
		else
		{
			System.out.println("none");
		}

	}

}

