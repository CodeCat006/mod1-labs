package lab19;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ProgramWithExecutor {

	public static void main(String[] args) throws InterruptedException {
		Counter counter = new Counter();
		ExecutorService executor = Executors.newFixedThreadPool(5);
		
		for (int i = 0; i < 5; i++) {
			executor.submit(new Worker(counter));
		}
		
		executor.shutdown();
		if (executor.awaitTermination(1, TimeUnit.MINUTES)) {
		    System.out.println("Expected value: 50000");
		    System.out.println("Actual value: " + counter.getValue());
		} else {
		    System.out.println("Tasks did not finish in time.");
		}
	}

}
