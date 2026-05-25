package com.ramya.practice;

public class MultiThreading {
	public static void main(String[] args) {
		ChildClass t = new ChildClass();
		RunnableClass t1 = new RunnableClass();
//		t1.run();
		Thread t2 = new Thread(t1);
		t2.setPriority(Thread.MIN_PRIORITY);
		t.setPriority(Thread.MAX_PRIORITY);
		t2.start();
		try {
			t.sleep(10000L);
		}
		catch(InterruptedException exception) {
			System.out.println(exception.getMessage());
		}
		
		t.start();
		
		for(int i =0; i<100;i++) {
			System.out.println("Parent thread");
		}
		
	}

}

class ChildClass extends Thread{
	
	@Override
	public void run() {
		for(int i =0; i<100 ; i++) {
			System.out.println("Child thread");
		}
		
	}

}


class RunnableClass implements Runnable{
	@Override
	public void run() {
		for(int i =0 ; i<100 ; i++) {
			System.out.println("Inside Runnable Class");
		}
		
	}
}
