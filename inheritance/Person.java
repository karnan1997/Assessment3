package org.ictkerala.inheritance;

public class Person {
		String name;
		int age;
		Person(){
			System.out.println("Default constructor");
		}
Person(String name,int age){
	this.name=name;
	this.age=age;
}
void displayInfo() {
	System.out.println("Name : "+name);
	System.out.println("age : "+age);
}
	}

