package com.Java8Feature;

@FunctionalInterface
interface In01{
	void method1();
}

@FunctionalInterface
interface In02 extends In01{
	
//	Invalid '@FunctionalInterface' annotation; In02 is not a functional interface
//	void method2();  
}


public class Fuctional_Interface06 {

	public static void main(String[] args) {
		In02 t1 = () -> System.out.println("Method 1 called !!");
		t1.method1();

	}

}
