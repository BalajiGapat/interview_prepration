package c_thread_synchronization;

class BankAccount {
	private int balance = 1000;

	public void withdraw(int amount) {
		if (balance >= amount) {
			// Simulate time delay

			try {
				Thread.sleep(10); // sleep for 500 mili-second
				balance -= amount;
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		} else {
			System.out.println("Insufficient Funds.");
		}
	}

	public int getBalance() {
		return this.balance;
	}
}

public class RaceConditionExample {
	public static void main(String[] args) throws InterruptedException {
		BankAccount account = new BankAccount();

		Thread t1 = new Thread(() -> {
			account.withdraw(100);
		});

		Thread t2 = new Thread(() -> {
			account.withdraw(100);
		});

		t1.start();
		t2.start();

		Thread.sleep(600);

		System.out.println("Remaining balance: " + account.getBalance());

	}
}
