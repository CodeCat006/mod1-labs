package lab7;

import java.util.ArrayList;
import java.util.Random;

public class VehicleRace {

	public static void main(String[] args) {
		ArrayList<Vehicle> vehicles = new ArrayList<>();
		try {
			for (int i = 1; i <= 3; i++) {
				vehicles.add(new Vehicle(0, i));
			}
			/*
			 * vehicles.add(new Vehicle(0, 1)); vehicles.add(new Vehicle(0, 2));
			 * vehicles.add(new Vehicle(0, 3));
			 */
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
			return;
		}

		for (Vehicle vehicle : vehicles) {
			String vehicleDetails = vehicle.getDetails();
			System.out.println(vehicleDetails);
		}
		System.out.println("Total vehicles: " + Vehicle.getCount());
		Random rand = new Random();
		boolean raceFinished = false;
		while (raceFinished == false) {
			for (Vehicle vehicle : vehicles) {
				int n = rand.nextInt(10) + 1;

				vehicle.accelerate(n);
				String vehicleDetails = vehicle.getDetails();
				System.out.println(vehicleDetails);
				if (vehicle.getDistanceTravelled() >= 1000) {
					System.out.println("WINNER! " + vehicleDetails);
					raceFinished = true;
					break;
				}
			}
		}

	}
}