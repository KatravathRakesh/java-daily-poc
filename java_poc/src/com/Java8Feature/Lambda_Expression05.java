package com.Java8Feature;

@FunctionalInterface
interface In5 {
	public int hello(String s);
}

public class Lambda_Expression05 {

	public static void main(String[] args) {
		In5 t5 = s ->{
			return s.length();
		};
		
		System.out.println("String Length : "+t5.hello("Hello , My Name is K Rakesh!!"));

	}

}
