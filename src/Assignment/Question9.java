package Assignment;

import java.util.Scanner;

public class Question9 {
//Program to check the given number is Armstrong or not
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int r,sum=0;
		System.out.println("Enter a number: ");
		int a=sc.nextInt();
		int number=a;
		while(a!=0)
		{
			r=a%10;
			sum=sum+(r*r*r);
			a=a/10;
		}
		if(number==sum)
		{
			System.out.println("Entered number is armstrong");
		}
		else
		{
			System.out.println("Entered number is not armstrong");
		}
	}

}
