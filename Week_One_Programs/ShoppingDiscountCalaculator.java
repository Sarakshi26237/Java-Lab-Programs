package Week_One_Programs;

import java.util.Scanner;

public class ShoppingDiscountCalaculator {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		int pa;
		double discount,payamount,discamount;
		System.out.println("Enter purchase amount: ");;
		pa = sc.nextInt();
		
		if(pa<1000)
			discount = 0.00;
		
		else if(pa>=1000 && pa<=4999)
			discount = 0.05;
		
		else if(pa>=5000 && pa<=9999)
			discount = 0.1;
		
		else
			discount = 0.15;
		
		discamount = pa*discount;
		payamount = pa - discamount;
		
		System.out.println("Originial Purchase Amount: "+pa);
		System.out.println("Discount percentage: "+discount*100+"%");
		System.out.println("Discount amount: "+discamount);
		System.out.println("Final Amount: "+payamount);
		
		sc.close();		
		

	}

}
