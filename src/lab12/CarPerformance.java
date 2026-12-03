package lab12;

import java.util.ArrayList;

public class CarPerformance {

	public static void main(String[] args) {
		ArrayList<Car> cars = new ArrayList<>();
		cars.add(new Car("Vauxhall Corsa", 0));
		cars.add(new Car("Range Rover", 0));
		cars.add(new RacingCar("Ferrari", 0, "James", 2));
		cars.add(new RacingCar("Porsche", 0, "Oliver", 3));
		processCars(cars);

	}

	public static void processCars(ArrayList<Car> cars) {
		for (Car car : cars) {
			car.getToSixty();
			car.accelerate(2);
			System.out.printf("%s | Speed: %d mph %n", car.getModel(), car.getSpeed());
			if (car instanceof RacingCar) {
				RacingCar racingCar = (RacingCar) car;
				System.out.println("Driver: " + racingCar.getDriver());
			}
		}

	}
}