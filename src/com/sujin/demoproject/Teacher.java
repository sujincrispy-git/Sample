package com.sujin.demoproject;

public class Teacher {

	public void Student(String name)  {
	System.out.println("Student name : " +name);
	}
	
	public void Student(int Class)  {
		System.out.println("Student Class : " +Class);
		}
	
	public void Student(Double Percentage)  {
		System.out.println("Student Percentage : " +Percentage);
		}

public static void main(String args[]) {
	Teacher a  = new Teacher();
	a.Student("Sujin");
	a.Student(8);
	a.Student(77.55);
}
}