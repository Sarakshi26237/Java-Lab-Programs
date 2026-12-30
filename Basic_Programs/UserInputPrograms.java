package Basic_Programs;

import java.util.Scanner; //To import Scanner class only, 'Scanner' instead of '*' in java.util package

public class UserInputPrograms 
{

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in); //ClassName object_name = new Constructor(input) : Constructor should be same as class name.
		
		int id;
		String name; // name is an object of String Class. String is a pre-defined class used to work with group of characters
		float cgpa;
		
		System.out.println("Enter id: ");
		//Static methods do not require object creation. Instance methods (next() for e.g.), need object creation
		id = sc.nextInt();
		
		sc.nextLine(); //To consume new line stored in input buffer on pressing enter. Similar to C language.
		System.out.println("Enter Name: ");
		name = sc.nextLine();
		
		System.out.println("Enter CGPA: ");
		cgpa = sc.nextFloat();
	
		System.out.println("ID = "+id);
		System.out.println("Name = "+name);
		System.out.println("CGPA = "+cgpa);
		
		sc.close();
		//To close Class Object
	}
	
}