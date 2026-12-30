package Week_One_Programs;

import java.util.Scanner;

public class ATMWithdrawalSystem {

	public static void main(String[] args) 
	{
			
		Scanner sc = new Scanner(System.in);
		
		double balance;
		int withdrawal;
		
		System.out.println("Enter account balance: ");
		balance = sc.nextDouble();
		System.out.println("Enter withdrawal amount: ");
		withdrawal = sc.nextInt();
		
		if(balance<0)
			System.out.println("Invalid balance.");
		
		else if(withdrawal<=0)
			System.out.println("Invalid withdrawal amount.");
		
		else if(withdrawal%100!=0)
			System.out.println("Not a multiple of 100.");
		
		else
		{
				if(balance>=withdrawal)
				{
					balance -= withdrawal;
					System.out.printf("Remaining balance: %.2f",balance);
				}
				else
					System.out.println("Insufficient balance amount.");
		}
		
		sc.close();
		
		
	}

}
