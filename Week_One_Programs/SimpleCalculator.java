package Week_One_Programs;

import java.util.Scanner;

public class SimpleCalculator {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		int a,b,choice;
		
		System.out.println("Enter two integers: ");
		a = sc.nextInt();
		b = sc.nextInt();
		
		System.out.println("Choose an operation: ");
		System.out.printf(" 1. Addition\n 2. Subtraction\n 3. Multiplication\n 4. Dvision\n 5. Modulo Division.\n");
		
		choice = sc.nextInt();
		
		switch(choice)
		{
		
		case 1:
			System.out.printf("%d + %d = %d",a,b,a+b);
			break;
			
		case 2:
			System.out.printf("%d - %d = %d",a,b,a-b);
			break;
			
		case 3:
			System.out.printf("%d * %d = %d",a,b,a*b);
			break;
		
		case 4:
			if(b!=0)
				System.out.printf("%d / %d = %d",a,b,a/b);
			else
				System.out.println("Division by 0 is not possible.");
			break;
			
		case 5:
			if(b!=0)
				System.out.printf("%d % %d = %d",a,b,a%b);
			else
				System.out.println("Division by 0 is not possible.");
			
		default:
			System.out.println("Invalid choice.");
		
		}
		
		sc.close();
		
	}

}
