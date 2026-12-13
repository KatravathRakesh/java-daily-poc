package com.Java8Feature;

public class Lambda_Expression04_Real_Ex_Thread {

	public static void main(String[] args) {
		
		System.out.println("Main  Method Started !!");
		Runnable r = () -> {
			for(int i=0;i<10;i++) {
				System.out.println("Thread1 : "+i);
			}
			
		};
		
		
/// Lambda Expression With RealWorld Example Below one 

//		() -> {
//			for(int i=0;i<10;i++) {
//				System.out.println("Thread1 : "+i);
//			}
//			
//		};
		
		Thread t = new Thread(r);
		t.start();
		
		for(int i=0;i<10;i++) {
			System.out.println("Main : "+i);
		}

		
		System.out.println("Main Method Ended !!");
	}

}
