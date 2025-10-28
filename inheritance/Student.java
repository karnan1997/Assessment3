package org.ictkerala.inheritance;

public class Student extends Person {

String course;
Student(){
	System.out.println("student default constructor"); }

	Student(String name,int age ,String course) {
	super(name,age);
	this.course=course;
	}
	void displayInfo() {
		super.displayInfo();
		System.out.println("course:" +course );
	

	}

}
