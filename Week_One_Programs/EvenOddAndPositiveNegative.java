package Week_One_Programs;

import java.util.Scanner;

public class EvenOddAndPositiveNegative {

	public static void main(String[] args) 
	{
		
		Scanner sc  = new Scanner(System.in);
		
		int num;
		System.out.println("Enter a number: ");
		num = sc.nextInt();
		
		if (num%2 == 0)
		{
			if(num > 0)
				System.out.printf("%d is a positive even number.",num);
			
			else if(num < 0)
				System.out.printf("%d is a negative even number.",num);
				
			else
				System.out.println("0 is even and neither positive nor negative.");
		}
		else
		{
			if(num > 0)
				System.out.printf("%d is a positive odd number.",num);
			
			else
				System.out.printf("%d is a negative odd number.",num);
				
		}
		
		sc.close();
		

	}

}
