package com.braindata.bankmanagement.client;

import com.braindata.bankmanagent.service.*;
import com.braindata.bankmangement.serviceImpl.*;
import java.util.*;

public class Test {

	public static void main(String[] args) {
		
		Rbi bank = new Sbi();
		Scanner sc = new Scanner(System.in);
		boolean flag=true;
		int ch;
		do {
			
			System.out.println("Enter Your Your Choice");
			System.out.println("1:Create Account");
			System.out.println("2:Display All Details");
			System.out.println("3:Deposite Money");
			System.out.println("4:Withdrwal Money");
			System.out.println("5:Check Balance");
			System.out.println("0:Exit");
			
			ch=sc.nextInt();
			switch(ch) {
			
			case 1:bank.createAccount();
			break;
			
			case 2:bank.displayAllDetails();
			break;
			
			case 3:bank.depositemoney();
			break;
			
			case 4:bank.withdrawal();
			break;
			
			case 5 : bank.balanceCheck();
			break;
			
			case 0:
				flag = false;
				System.out.println("Thank You");
				break;
			
			default : System.out.println("Invalid Input");	
				
			}
			
			
		}while(flag);
		
		
		
		
		
		
	}
	
	
}
