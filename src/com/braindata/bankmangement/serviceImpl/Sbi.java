package com.braindata.bankmangement.serviceImpl;
import java.util.*;
import com.braindata.bankmanagent.model.Account;
import com.braindata.bankmanagent.service.Rbi;

public class Sbi implements Rbi {

	Account ac = new Account();
	Scanner sc = new Scanner(System.in);
	Random rn = new Random ();
	public void createAccount()
	{
		System.out.println("Please Enter Your Name : ");
		ac.setName(sc.next());
		ac.setAccNo(1000);
		
		System.out.println("Please Enter Your Mobile No : ");
		ac.setMobNo(sc.next());
		
		System.out.println("Please Enter Your Addhar No : ");
		ac.setAdharNo(sc.next());
		
		System.out.println("Please Enter Your Gender : ");
		ac.setGender(sc.next());
		
		System.out.println("Please Enter Your Age : ");
		ac.setAge(sc.nextInt());
		
		System.out.println("Emter Min Amount To create Account");
		ac.setBalance(sc.nextDouble());

	}
	public void displayAllDetails()
	{
		System.out.println("Enter Your Account No: ");
		int d =sc.nextInt();
		System.out.println(ac.getAccNo());
		System.out.println(ac.getName());
		System.out.println(ac.getMobNo());
		System.out.println(ac.getAdharNo());
		System.out.println(ac.getGender());
		System.out.println(ac.getAge());
		
	}
	public void depositemoney()
	{
		System.out.println("Enter Amount You Want to Deposite :");
		double de = sc.nextDouble();
		double new_bal=de+ac.getBalance();
		ac.setBalance(new_bal);
		System.out.println("Your Balance is " +ac.getBalance());
				
	}
	public void withdrawal()
	{
		int otp = rn.nextInt(1000, 9999);
		System.out.println(otp+" This is you OTP to Check Balance");
		System.out.println("Please Enter Valid OTP");
		int userotp=sc.nextInt();
		System.out.println("Enter Amount You Want To Withdraw :");
		double with =sc.nextDouble();
		double new_bal=ac.getBalance()-with;
		ac.setBalance(new_bal);
		System.out.println("Your Balance is  "+ac.getBalance());
		
		
	}
	public void balanceCheck()
	{
		
		System.out.println(" Please Enter Your Account No : ");
		int no = sc.nextInt();
		
		
		if(no==ac.getAccNo())
		{
			int otp = rn.nextInt(1000, 9999);
			System.out.println(otp+" This is you OTP to Check Balance");
			System.out.println("Please Enter Valid OTP");
			int userotp=sc.nextInt();

			if(otp==userotp);
			{
				System.out.println("Your balance is " + ac.getBalance());
			}
		
		}else 
		{
			System.out.println("Invalid Account No , Please Enter Correct Account No  ");
		}
			
	}
		

	
	
}
