package org.ictkerala.education;

public abstract class Person {
	String name;
	int age;
	public Person(String name,int age) {
		this.name =name;
		this.age =age;
	}
	void displayInfo() {
		System.out.println("Name:" +name);
		System.out.println("age:" +age);
	}
	abstract void role();
}
