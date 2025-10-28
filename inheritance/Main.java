package org.ictkerala.inheritance;

public class Main {

	public static void main(String[] args) {
		Teacher t1=new Teacher();
		Teacher t2=new Teacher("Anu",31,"English");
		Student s1=new Student("john",20,"commerce");
		System.out.println("calling method");
		t1.displayInfo();
		t2.displayInfo();
		s1.displayInfo();
		
	}

}
