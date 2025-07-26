package c_thread_synchronization;

class Counter {
	private int count = 0;

	public void incrementCount() {
		this.count += 1; // Not Synchronized - may lead to race condition
	}

	public int getCount() {
		return this.count;
	}
}

public class WithoutSynchronization {

	public static void main(String[] args) throws InterruptedException {

		Counter counter = new Counter();

		Thread t1 = new Thread(() -> {
			for (int i = 0; i < 1000; i++)
				counter.incrementCount();
		}, "thread-1");

		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 1000; i++)
				counter.incrementCount();
		});

		t1.start();
		t2.start();

		// Let the current thread (in this case, the main thread) wait until thread t1 finishes.
 		// It does not make t2 wait. Thread t2 runs independently and is not affected by
		t1.join();

		// Let the current thread (in this case, the main thread) wait until thread t1 finishes.
		// This does NOT affect t1 (it's already finished at this point).
		t2.join();

		System.out.println("final count without sync: " + counter.getCount());
	}

}
