package basicpacakge;

import java.util.Scanner;

public class three {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter numbers:");
		
		int a=sc.nextInt();
		int temp=a;
		int rev=0;
		while(a>0)
		{
			int rem=a%10;
			rev=rev*10+rem;
			a=a/10;
		}
		System.out.println("reverse of enterd number ="+rev);
		}

	}


