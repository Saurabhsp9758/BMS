package com.sp.serviceImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.sp.config.DbConnection;
import com.sp.model.Account;
import com.sp.service.RBI;

public class SBI implements RBI {

	Scanner sc = new Scanner(System.in);
	
	Connection con = DbConnection.getConnection();
	
	Account ac = new Account();
	
	@Override
	public void createAccount() {
		
		System.out.println("Enter Account No");
		ac.setAcno(sc.nextInt());
		
		System.out.println("Enter Account Holder Name");
		ac.setName(sc.next() + sc.nextLine());
		
		System.out.println("Enter Address");
		ac.setAddress(sc.next() + sc.nextLine());
		
		System.out.println("Enter Adhar Card No");
		ac.setAdharno(sc.nextLong());
		
		System.out.println("Enter Mobile No");
		ac.setMobno(sc.nextLong());
		
		System.out.println("Enter Pan Card No");
		ac.setPancard(sc.next() + sc.nextLine());
		
		System.out.println("Enter Gender");
		ac.setGender(sc.next());
		
		System.out.println("Enter Acoount Balance");
		ac.setBalance(sc.nextDouble());
		
		
		// step 3: Create SQL Query.
		
		String create = "create table account( acno int primary key, name varchar(20), address varchar(40), adharno bigint, mobileno bigint,  panno varchar(10),  gender varchar(6), balance double)";
		
		String insert = "insert into account values(?, ?, ?, ?, ?, ?, ?, ?)";
		
		// step 4: Create PreparedStatement(I) object.
        try {
        	
		     PreparedStatement ps = con.prepareStatement(insert);
		
		     ps.setInt(1, ac.getAcno());
		     ps.setString(2, ac.getName());
		     ps.setString(3, ac.getAddress());
		     ps.setLong(4, ac.getAdharno());
		     ps.setLong(5, ac.getMobno());
		     ps.setString(6, ac.getPancard());
		     ps.setString(7, ac.getGender());
		     ps.setDouble(8, ac.getBalance());
		     
		 // step 5 : Execute the SQL Query.
		     ps.execute(create);
		     ps.execute();
		     
		 System.out.println("****Account Created Successfully....!!****");
		     
		}
		catch(SQLException e) {
			System.out.println(e.getMessage());
		}	
	}

	
	@Override
	public void showDetails() {
		
		System.out.println("Enter Account Number");
		int acno = sc.nextInt();
		
		// step 3: Create SQL Query.
		String sql = "select * from account where acno = ?";
		
		//  step 4: Create PreparedStatement(I) object.
		
        try {
        	
		    PreparedStatement ps = con.prepareStatement(sql);
		    ps.setInt(1, acno);
		    
		    ResultSet rs = ps.executeQuery();
		   
		    if(rs.next()) {
		    	System.out.println("************Account Holder Informtion**************");
			    System.out.println("Enter Account No: "  + rs.getInt("acno"));
			    System.out.println("Enter Account Holder Name: "  + rs.getString("name"));
			    System.out.println("Enter Address: "  + rs.getString("address"));
			    System.out.println("Enter Adhar Card No: "  + rs.getLong("adharno"));
			    System.out.println("Enter Mobile No: "  + rs.getLong("mobileno"));
			    System.out.println("Enter Pan Card No: "  + rs.getString("panno"));
			    System.out.println("Enter Gender: "  + rs.getString("gender"));
			    System.out.println("Enter Balance: "  + rs.getDouble("balance"));
			    System.out.println("****************************************************");
		    }
		    else 
		    {
		    	System.out.println("please check... Enter valid data only!!!");
		    }    
        }
        catch(SQLException e) {
        	System.out.println(e.getMessage());
        }	
	}

	
	@Override
	public void depositMoney() {
		
		System.out.println("Enter Money to Deposite");
		double depositeMoney = sc.nextDouble();	
		
		System.out.println("Enter Account Number:");
		int acNo = sc.nextInt();
			
		// step 3: Create SQL Query.
		String deposite = "update account set balance = balance+? where acno = ?";
		
		String select = "select balance from account where acno = ?";
	
		try {
			
		//  step 4: Create PreparedStatement(I) object.
			PreparedStatement ps = con.prepareStatement(deposite);
			
			ps.setDouble(1, depositeMoney);
			ps.setInt(2, acNo);
			
		// step 5 : Execute the SQL Query.
		    ps.executeUpdate();
		    
		    System.out.println("Successfulyy Deposited amount");
		    
		    
		//  step 4: Create PreparedStatement(I) object.
			PreparedStatement ps1 = con.prepareStatement(select);
			
			ps1.setInt(1, acNo);
			
		// step 5 : Execute the SQL Query.
			ResultSet rs = ps1.executeQuery();
			
			if(rs.next()) {
				System.out.println("Updated Balance / Available balance is:" + rs.getDouble("balance"));
			}
			else {
				System.out.println("Deposite failed ! Account not Found");
			}
			 
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());	
		}
    }

	@Override
	public void withdrawlMoney() {
		
		System.out.println("Enter Money Withdrwal");
		double WithdrwalMoney = sc.nextDouble();
		
		System.out.println("Enter Account acno");
		int acNo = sc.nextInt();
		
		// step 3: Create SQL Query.
		String withdraw = "update account set balance = balance-? where acno = ? ";
		
		String select = "select balance from account where acno = ?";
		
		try {
			
		//  step 4: Create PreparedStatement(I) object.
			PreparedStatement ps = con.prepareStatement(withdraw);
				
			ps.setDouble(1, WithdrwalMoney );
			ps.setInt(2, acNo);
				
		// step 5 : Execute the SQL Query.
			ps.executeUpdate();
				
		  System.out.println("Successfulyy Withdral amount");
		
	    //  step 4: Create PreparedStatement(I) object.
		    PreparedStatement ps1 = con.prepareStatement(select);
				
		    ps1.setInt(1, acNo);
				
		// step 5 : Execute the SQL Query.
				ResultSet rs = ps1.executeQuery();
				
				if(rs.next()) {
					System.out.println("Updated Balance / Available balance is:" + rs.getDouble("balance"));
				}
				else {
					System.out.println("Deposite failed ! Account not Found");
				}
				
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());	
		}
     }
	
	

	@Override
	public void balanceCheck() {
		
		System.out.println("Enter Account acno");
		int acNo = sc.nextInt();
		
		// step 3: Create SQL Query.
		
		String check = "select acno, name, address, balance from account where acno = ? ";
		
		
	    //  step 4: Create PreparedStatement(I) object.
		
		try {
			
			PreparedStatement ps = con.prepareStatement(check);
			
			ps.setInt(1, acNo);
			
		// step 5 : Execute the SQL Query.
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				 System.out.println("**************Check Balance*****************");
				 System.out.println("Account No: "  + rs.getInt("acno"));
				 System.out.println("Account Holder Name: "  + rs.getString("name"));
				 System.out.println("Accountant Address: "  + rs.getString("address"));
				 System.out.println("Accountant Balance: "  + rs.getDouble("balance"));	
			}
			else {
				System.out.println("Failed to Check Balance....!");
			}	
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}	
	}
}
