package com.languagefun;

public class Method {
	//Addition
	static int add (int a, int b) {
		return a + b;
	}
	
	//subtraction
	static int subtract (int a, int b) {
		return a - b;
	}
	//multiplication
	static int multiply (int a, int b) {
		return a * b;
	}
	//division
	static int div (int a, int b){
		return a / b;
	}
	//modulus
	static int modulus(int a, int b) {
		return a % b;
	}
	public static void main(String[] args) {
		int a = 20, b = 5;
		int sum = add(a, b);
		int diff = subtract(sum, b);
		int product = multiply(diff, b);
		int quotient = div(product, b);
		int mod = modulus(quotient, b);
		System.out.println("Addition = " + sum);
		System.out.println("Subtraction = "+ diff);
		System.out.println("Multiplication = " + product);
		System.out.println("Division = " + quotient);
		System.out.println("Modulus = " + mod);
	}
	
}
