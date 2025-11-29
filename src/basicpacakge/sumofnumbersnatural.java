package basicpacakge;

import java.util.Scanner;

public class sumofnumbersnatural {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum=0;
		System.out.println("entrer the 10 natural numbers");
		for (int i=0;i<10;i++)
		{
			sum+=sc.nextInt();
		}
		System.out.println("sum of 10 natural numbers="+sum);
		}
	}


