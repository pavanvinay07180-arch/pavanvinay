package com.operators;

public class testdemoternaryoperators {

	public static void main(String[] args) {
	int max=0;
	int a=100;
	int b=200;
	
	max=(a>b)?a:b;
	System.out.println("max of the given values" + max);
	
	int max1=0;
	int x=10;
	int y=20;
	int z=30;
	
	max1=(x>y)?(x>z?x:z):(y>z?y:z);
	System.out.println("max1 of the given values" + max1);
	
	int max2=0;
	int p=10000;
	int q=20;
	int r=3000;
	int s=2000;
	int t=80000;
	
	max2=(p>q)?(q>r?q:r)*(r>s?r:s):(s>t?s:t);
	System.out.println("max2 of the given value" + max2);
	}

}
