package com.rideapp.model;
import java.util.*;



public class Rider {
	
		private int riderId ;
		private String name;
		private String phoneNumber;
		private double walletBalance;
		
		
		Scanner s1 = new Scanner(System.in);
		
		public int  getRiderId()
		{
			return riderId;
			
		}
		
		public void setRiderId( int riderId )
		{
			this.riderId = riderId;
			
		}
		
		public String  getName()
		{
			return name;	
		}
		
		public void setName(String name )
		{
			this.name = name;
		}
		
		
		
		public String  getPhoneNumber()
		{
			return phoneNumber;
		}
		
		public void setPhoneNumber(String phoneNumber)
		{
			
			if (phoneNumber != null && phoneNumber.matches("\\d{10}"))
			{
				this.phoneNumber=phoneNumber;
			}
			else
			{
				System.out.println("Enter the valid Number");
			}
		}
		
		
		
		public double  getWalletBalance()
		{
			return walletBalance;
			
		}
		
		
		
		
		public void setWalletBalance(double walletBalance)
		{
			this.walletBalance = walletBalance;
			
		}

		
		public boolean deductFare(double amount)
		{
			if (walletBalance >=amount)
			{
				walletBalance = walletBalance-amount;
			}
			
			else 
			{
				System.out.println("Insufficient fund ");
			}
			return false;
			
			
			
		}
		
		
		
		
		

}


