package lab19;
import java.util.ArrayList;

public class Program {

	public static void main(String[] args) throws InterruptedException {
		ArrayList<Thread> threads = new ArrayList<>();
		Counter counter = new Counter();
		
		for (int i = 0; i < 5; i++) {
			Thread t = new Thread(new Worker(counter));
			t.start();
			threads.add(t);

		}
		for (Thread t : threads) {
			t.join();
		}
		System.out.println("Expected value: 50000");
		System.out.println("Actual value: " + counter.getValue());
	
	}

}
