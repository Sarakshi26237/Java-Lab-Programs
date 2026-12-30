package Week_One_Programs;

import java.util.Scanner;

public class VoteEligibilityAndDrivingLicense {

	public static void main(String[] args)
	{
		
			Scanner sc = new Scanner(System.in);
		
			int age;
		
			System.out.println("Enter Age: ");
			age = sc.nextInt();
			
			if(age<0)
				System.out.println("Invalid age.");
			else 
			{
			
				if(age>=18)
					System.out.println("Person is eligible to vote and apply for a driving license");
				else
					System.out.println("Person is neither eiligible to vote nor apply for driving license.");
				
				if(age >= 60)
					System.out.println("Person qualifies as a senior citizen.");
			
			}
		
			sc.close();

	}

}
