package com.sp.Application;

import com.sp.service.RBI;
import com.sp.serviceImpl.SBI;

import java.util.Scanner;

public class BankApplication {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		RBI rbi = new SBI();
	
		System.out.println("********WELCOME TO RBI BANK APLLICATION*********");
		System.out.println("Enter 1 for Create Account");
		System.out.println("Enter 2 for View Account Details");
		System.out.println("Enter 3 for Deposite Money");
		System.out.println("Enter 4 for Withdrwal Money");
		System.out.println("Enter 5 for Check Balance ");
		System.out.println("Enter 6 for Exit");
		System.out.println("=============================================");
		
		System.out.println("Enter Choice Here.....!!");
		int ch = sc.nextInt();
		
		switch (ch) {
		
		case 1: 
			 rbi.createAccount();
			break;	
        case 2: 
			rbi.showDetails();
			break;
		case 3:
            rbi.depositMoney();
			break;
        case 4: 
			rbi.withdrawlMoney();
			break;
        case 5: 
			rbi.balanceCheck();
			break;	
        case 6: 
			System.out.println("*******Thanks for Banking With us.. Visit Again*******");
			System.exit(0);
			break;
			
        default: 
			System.out.println("!!!....Wrong input Provided....!!! choose valid choice");
			break;
			
		}
				
	}

}
