package a_thread_creation_using_thread_class;

public class MyThread extends Thread {

	@Override
	public void run() {

		// Print details about the current thread
		System.out.println("Child Thread Details:");
		System.out.println("Child thread name: " + Thread.currentThread().getName());
		System.out.println("Child thread id: " + Thread.currentThread().getId());
		for (int i = 1; i <= 5; i++) {
			System.out.println("Child thread: " + i);
			try {
				Thread.sleep(500); // Sleep for 500 mili-second
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
