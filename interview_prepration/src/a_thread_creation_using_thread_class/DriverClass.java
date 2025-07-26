package a_thread_creation_using_thread_class;

public class DriverClass {
	public static void main(String[] args) {
		
		System.out.println("Main Thread Name: "+Thread.currentThread().getName());
		System.out.println("Main Thread Id: "+Thread.currentThread().getId());
		System.out.println("Main Thread Priority: "+Thread.currentThread().getPriority());
		
		
		MyThread t1=new MyThread(); // Create thread Object
		t1.setName("Worker Thread 1"); // Set custom name
		
		System.out.println("Before starting t1 isAlive: "+t1.isAlive());
		t1.start(); // Start the thread(calls to run() immediately)
		System.out.println("After starting t1 isAlive: "+t1.isAlive());
		
		try {
			t1.join(); // Let the main thread to wait until t1 finishes
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("After join, t1 isAlive: "+t1.isAlive());
		
		System.out.println("Main thread existing.");
		
	}
}
