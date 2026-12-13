package com.Java8Feature;

@FunctionalInterface
interface In3 {
	int multi(int n);
}

public class Lambda_Expression03 {

	public static void main(String[] args) {
		In3 t3 = n -> n*n;
		
///   The below one is lambda Expression in this way also
//		n -> n*n;
		
		System.out.println("Multiplication of Num : "+ t3.multi(5));
	}

}
