package Assignment;

import java.util.Scanner;

public class Question11 {
//Program to find the positive numbers,negative numbers and zeros from the given set
	public static void main(String[] args) {
		int a[]= new int[6]; 
		int pos=0,neg=0,zero=0;//DECLARING ARRAY AND SIZE 
		Scanner sc=new Scanner(System.in); 
		System.out.println("ENTER THE NUMBERS:"); 
		for(int i=0;i<6;i++) 
		{ 
		a[i]= sc.nextInt();  //READING VALUES INTO ARRAY 
		} 
		for(int i=0;i<6;i++) 
		{ 
		if (a[i]>0) 
		{ 
		pos++;    
		//COUNTING POSITIVE NUMBERS 
		} 
		else if(a[i]<0) 
		{ 
		neg++;    
		//COUNTING NEGATIVE NUMBERS 
		} 
		else if(a[i]==0) 
		{ 
		zero++;   //COUNTING ZEROES 
		} 
		} 
		System.out.println("Number of positive numbers: "+pos); 
		System.out.println("Number of negative numbers: "+neg); 
		System.out.println("Number of zeroes: "+zero);
	}

}
