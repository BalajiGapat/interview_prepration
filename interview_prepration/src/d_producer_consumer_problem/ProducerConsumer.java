package d_producer_consumer_problem;

class Buffer {

	private int[] buffer;
	private int count = 0; // Number of items in buffer

	public Buffer(int bufferSize) {
		this.buffer = new int[bufferSize];
	}

	// Producer adds item to buffer
	public synchronized void produce(int item) {
		while (count == buffer.length) {
			try {
				System.out.println("Buffer is full. Producer waiting...");
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		buffer[count] = item;
		count++;
		System.out.println("Produced: " + item+" current buffer size: "+count);
		notify(); // notify to waiting consumer
	}

	// Consumer remove item from buffer
	public synchronized int consume() {
		while (count == 0) {
			try {
				System.out.println("Buffer is empty. Consumer waiting...");
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		count--;
		int item = buffer[count];
		System.out.println("Consumed: " + item+" current buffer: "+count);
		notify(); // Notify to waiting producer
		return item;
	}

}

public class ProducerConsumer {
		
	public static void main(String[] args) {
		Buffer buffer = new Buffer(5);

		// Create Producer thread
		Thread producer = new Thread(() -> {
			for (int i = 1; i <= 10; i++) {
				buffer.produce(i);
				try {
					Thread.sleep(300);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		// Consumer thread
		Thread consumer = new Thread(() -> {
			for (int i = 1; i <= 10; i++) {
				buffer.consume(); 
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		producer.start();
		consumer.start();
		
	}

}
