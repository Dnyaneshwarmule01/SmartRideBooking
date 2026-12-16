package com.rideapp.main;
import java.io.*;
import java.lang.*;
import java.util.*;
import com.rideapp.model.Rider;


public class Main {

	public static void main(String[] args) 
	{
		Scanner s1= new Scanner(System.in);
		Rider r1 =new Rider();
		
		
		System.out.println("Enter the rider id");
		int id = s1.nextInt();
		
		System.out.println("Enter the rider name");
		String name = s1.next();
		
		
		System.out.println("Enter the rider ph.number");
		String number = s1.next();
		
		System.out.println("Enter the amount ");
		double amount = s1.nextDouble();
		
		
		r1.setRiderId(id);
		r1.setName(name);
		r1.setPhoneNumber(number);
		r1.setWalletBalance(5000);
		r1.deductFare(amount);
		
		
		
		System.out.println(r1.getRiderId());
		System.out.println(r1.getName());
		System.out.println(r1.getPhoneNumber());
		System.out.println(r1.getWalletBalance());
		
		
		
		

	}

}
