package org.ictkerala.constructors;

public class Sum {
	int num1;
	int num2;
	//constructor
	Sum() {
	num1=10;
	num2=20;
	}
	//overload method
	void getresult() {
		System.out.println("sum="+(num1+num2));
	}
	int getResult(int a,int b) {
		num1=a;
		num2=b;
		return num1+num2;
	}
	double grtResult(int a,duouble b) {
		return a+b;
	}
}
