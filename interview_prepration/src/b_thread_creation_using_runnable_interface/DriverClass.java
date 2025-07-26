package b_thread_creation_using_runnable_interface;

public class DriverClass {
	public static void main(String[] args) {

		Thread t1 = new Thread(new MyThread1(), "thread-1");
		Thread t2 = new Thread(new MyThread2(), "thread-2");

//		Thread t3 = new Thread(new Runnable() {
//			@Override
//			public void run() {
//				for (int i = 20; i < 30; i++) {
//					System.out.println("thread by lambda expression: " + i);
//				}
//			}
//
//		}, "thread-3");
		
		Thread t3 = new Thread(() -> {
			for (int i = 20; i < 30; i++) {
				System.out.println("thread by lambda expression: " + i);
			}
		});

		t1.start();
		t2.start();
		t3.start();
		
		// System.out.println("total thread count: "+Thread.activeCount());

	}
}
