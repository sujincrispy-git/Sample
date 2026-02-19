package com.sujin.demoproject;

public class Library extends Teacher {
//             public void fiction() {
//            	 System.out.println("fiction");
//             }
//             public void nonFiction() {
//            	 System.out.println("NonFiction");
//             }
//             public void selfHelp() {
//            	 System.out.println("selfHelp");
//             }
//             public void poetry() {
//            	 System.out.println("poetry");
//             }
//             public void business() {
//            	 System.out.println("business");
//             }
      @Override       
	public void Student(String name)  {
		System.out.println("Student name : " +name);
		}
		
		public void Student(int Class)  {
			System.out.println("Student Class : " +Class);
			}
           
             
             public static void main(String args[]) {
            	 Library L = new Library();
            	 
            	 L.Student("Sujin");
            		L.Student(8);
            	 
//            	 L.poetry();
//            	 BankAccount b = new BankAccount();
//            	 Teacher a  = new Teacher();

//            		L.tamil();
//            		L.english();
//            		L.maths();
//            		L.science();
//            		L.social();
             }
             
}
