package b_thread_creation_using_runnable_interface;

public class MyThread1 implements Runnable{

	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Mythread1: "+i);
			try {
				Thread.sleep(500); // Sleep for 500 mili-second
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
