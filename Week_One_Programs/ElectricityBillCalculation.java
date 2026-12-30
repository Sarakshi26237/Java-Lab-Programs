package Week_One_Programs;

import java.util.Scanner;

public class ElectricityBillCalculation {

	public static void main(String[] args) 
	{

			Scanner sc = new Scanner(System.in);
			
			int units;
			float bill;
			System.out.println("Enter number of units consumed:");
			units = sc.nextInt();
			
			if(units<=100)
				bill = units*2;
			else if(units<=200)
				bill = 100*2 + (units-100)*3;
			else if(units<=300)
				bill = 100*2 +100*3 + (units-200)*5;
			else
				bill = 100*2 +100*3 + 100*5 + (units-300)*7;
			
			System.out.printf("The total bill is: %.2f",bill);
			
			sc.close();
				

	}

}
