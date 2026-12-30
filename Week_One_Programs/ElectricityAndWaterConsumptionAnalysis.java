package Week_One_Programs;

import java.util.Scanner;

public class ElectricityAndWaterConsumptionAnalysis {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int eunits,wunits;
		
		System.out.println("Enter electricity consumption units: ");
		eunits = sc.nextInt();
		System.out.println("Enter water consumption (in litres): ");
		wunits = sc.nextInt();
		
		if(eunits<100 && wunits<5000)
			System.out.println("Low consumption.");
		
		else if((eunits>=100 && eunits<=300) || (wunits>=5000 && wunits<=10000))
			System.out.println("Moderate consumption.");
		else
			System.out.println("High consumption.");
		
		sc.close();

	}

}
