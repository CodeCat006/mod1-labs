package lab19;

public class Worker implements Runnable {
	public Worker (Counter counter) {
		this.counter = counter;
	}
private Counter counter;

@Override
public void run() {
	for (int i = 0; i < 10000; i++) {
	counter.increment();
}
}

}
