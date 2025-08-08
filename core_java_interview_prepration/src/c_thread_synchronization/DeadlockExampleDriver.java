package c_thread_synchronization;

class Deadlock {
	private final Object lock1 = new Object();
	private final Object lock2 = new Object();

	public void metod1() {
		synchronized (lock1) {
			System.out.println("Thread-1: holding lock1");

			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			synchronized (lock2) {
				System.out.println("Thread-1: Acquiring lock2");
			}

		}
	}

	public void method2() {
		synchronized (lock2) {
			System.out.println("Thread-2: Holding lock2");

			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			synchronized(lock1) {
				System.out.println("Thread-2: Acquiring lock1");
			}

		}
	}

}

public class DeadlockExampleDriver {

	public static void main(String[] args) {
		
		Deadlock deadlock=new Deadlock();
		
		Thread t1=new Thread(()->{
			deadlock.metod1();
		});
		
		Thread t2=new Thread(()->{
			deadlock.method2();
		});
		
		t1.start();
		t2.start();
		
	}
}
