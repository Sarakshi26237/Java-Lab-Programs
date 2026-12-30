package Week_One_Programs;

import java.util.Scanner;

public class LargestOfThreeNumbers {

	public static void main(String[] args) 
	
	{
		Scanner sc = new Scanner(System.in);
		
		int a,b,c;
		
		System.out.println("Enter three numbers: ");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		
		if(a==b && b==c)
			System.out.println("The three numbers are equal");
		
		else if(a==b || b==c || a==c)
			System.out.println("Two numbers are equal.");

		
		if(a>b)
		{
			if(a>c)
				System.out.printf("%d is the largest.",a);
			else
				System.out.printf("%d is the largest.",c);
		}
			
		else
		{
			if(b>c)
				System.out.printf("%d is the largest.",b);
			else
				System.out.printf("%d is the largest.",c);
		}
		
		
		sc.close();
			

	}

}
