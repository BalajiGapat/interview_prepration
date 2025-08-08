package b_thread_creation_using_runnable_interface;

public class MyThread2 implements Runnable {

	@Override
	public void run() {
		for (int i = 10; i < 20; i++) {
			System.out.println("Thread2: " + i);
			try {
				Thread.sleep(500); // sleep for 500 mili-second
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
