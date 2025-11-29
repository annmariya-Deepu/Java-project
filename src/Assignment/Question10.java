package Assignment;

import java.util.Scanner;

public class Question10 {
//Program to check whether an entered number is prime or not
	public static void main(String[] args) {
		int num;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number that has to be checked:");
		num=sc.nextInt();
		if(num<=2)
		{
			System.out.println("Entered number is prime");
		}
		for(int i=2;i<num;i++)
		{
			if(num%2==0)
		
		{
			System.out.println("Entered number is not prime");
		}
		else
		{
			System.out.println("Entered number is prime");
		}
	
		

	}

}
}