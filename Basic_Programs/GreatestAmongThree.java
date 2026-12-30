package Basic_Programs;

import java.util.Scanner;

public class GreatestAmongThree {

	public static void main(String[] args) 
	{
			Scanner sc = new Scanner(System.in);
			
			int a,b,c;
			System.out.println("Enter 1st number: ");
			a = sc.nextInt();
			System.out.println("Enter 2nd number: ");
			b = sc.nextInt();
			System.out.println("Enter 3rd number: ");
			c = sc.nextInt();
			
			if(a>b && a>c)
				System.out.printf("%d is greatest",a);
			else if (b>c && b>a)
				System.out.printf("%d is greatest",b);
			else
				System.out.printf("%d is greatest",c);
			sc.close();
	}

}