package com.sujin.demoproject;

public class BankAccount extends Teacher {
	public void accNum () {
	    System.out.println("0008880008");
		}
	public void branch () {
	    System.out.println("Tuticorin");
		}
	public void request () {
	    System.out.println("withdrawal");
		}
	public void display () {
	    System.out.println("display");
		}
	public void approve () {
	    System.out.println("approve");
		}
	
	public static void main(String args[]) {
		BankAccount b = new BankAccount();
		b.accNum();
		b.branch();
//		Teacher a  = new Teacher();
//		b.nonFiction();
//		b.maths();
//		b.science();
	}
		
}
