package com.Java8Feature;

@FunctionalInterface
interface In2 {
	int sum(int a, int b);
}


public class Lambda_Expression02 {

	public static void main(String[] args) {
		In2 t2 = (a,b) -> {
			int c = a+b;
			return c;
		};
		
///   The below one is lambda Expression --> With arg
//		(a,b) -> {
//			int c = a+b;
//			return c;
//		};
		
		System.out.println("Sum Of Two Num : "+ t2.sum(20, 30));

	}

}
