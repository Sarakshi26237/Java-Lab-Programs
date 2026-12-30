package Week_One_Programs;

import java.util.Scanner;

public class MarksAndGrades {

	public static void main(String[] args) 
	{
			Scanner sc = new Scanner(System.in);
		
			float m1,m2,m3,m4,m5,per,tot;
			System.out.println("Enter 5 Subject Marks out of 100: ");
			m1 = sc.nextFloat();
			m2 = sc.nextFloat();
			m3 = sc.nextFloat();
			m4 = sc.nextFloat();
			m5 = sc.nextFloat();
		
			tot = m1+m2+m3+m4+m5;
			per = tot/5;
		
			System.out.printf("Total marks: %.2f/500\n",tot);
			System.out.printf("Percentage: %.2f\n",per);
		
			if(per>=90)
				System.out.println("Grade: A");
			else if (per>=80)
				System.out.println("Grade: B");
			else if (per>=70)
				System.out.println("Grade: C");
			else if (per>=60)
				System.out.println("Grade: D");
			else if (per>=50)
				System.out.println("Grade: E");
			else
				System.out.println("Grade: Fail");
		
			sc.close();

	}

}
