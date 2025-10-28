package org.ictkerala.constructors;

import java.util.Scanner;

public class Addition {

	public static void main(String[] args) {
		Sum s=new Sum();
		s.getresult();
		int c=s.getresult();
		System.out.println(c);
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two values");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int result=s.getResult(n1, n2);
		System.out.println(result);
	}

}
