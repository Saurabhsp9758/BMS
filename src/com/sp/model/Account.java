package com.sp.model;

public class Account {
	
	private int acno;
	private String name;
	private String address;
	private long adharno;
	private long mobno;
	private String pancard;
	private String gender;
	private double balance;
	
	
	public int getAcno() {
		return acno;
	}
	
	public String getName() {
		return name;
	}
	
	public String getAddress() {
		return address;
	}
	
	public long getAdharno() {
		return adharno;
	}
	
	public long getMobno() {
		return mobno;
	}
	
	public String getPancard() {
		return pancard;
	}
	
	public String getGender() {
		return gender;
	}
	
	public double getBalance() {
		return balance;
	}
	
	
	
	public void setAcno(int acno) {
		this.acno = acno;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setAddress(String address) {
		this.address = address;
	}
	
	public void setAdharno(long adharno) {
		this.adharno = adharno;
	}
	
	public void setMobno(long mobno) {
		this.mobno = mobno;
	}
	
	public void setPancard(String pancard) {
		this.pancard = pancard;
	}
	
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}

}
