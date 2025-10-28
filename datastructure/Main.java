package org.ictkerala.datastructure;

public class Main {

	public static void main(String[] args) {
		Student[] s=new Student[4];
		s[0]=new Student(23,"geno");
		s[1]=new Student(24,"manvi");
		s[2]=new Student(25,"leo");
		s[3]=new Student(26,"mani");
		for (int i=0;i<s.length;i++) {
			System.out.println(s[i].rollno);
			System.out.println(s[i].name);
		}
		

	}

}
