package org.ictkerala.datastructure;

public class ExceptionDemo {
public static void main(String[] args) {
	int a=10,b=0;
	System.out.println("division");
	try {
	System.out.println(a/b);
	}
	catch(Exception e) {
		System.out.println("Exception due to division by zero");
	}
	System.out.println("completed");
}
}
