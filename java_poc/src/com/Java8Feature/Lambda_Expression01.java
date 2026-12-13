package com.Java8Feature;

@FunctionalInterface
interface In1 {
	public abstract void method1();
}

public class Lambda_Expression01 {

	public static void main(String[] args) {

		In1 t = () -> {
			System.out.println("Hello !, My name is Rakesh...");
		};
		
		
///   The below one is lambda Expression --> With No-arg
//		() -> {
//		System.out.println("Hello !, My name is Rakesh...");
//	};
		t.method1();

	}
}
