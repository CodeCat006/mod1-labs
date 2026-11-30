package lab7;


public class Vehicle {
	private int speed;
	private int lane;
	private int distanceTravelled;
	private RegistrationPlate registrationPlate;
	
	private static int count = 0;

	public Vehicle(int speed, int lane) {
		this.speed = speed;
		this.lane = lane;
		registrationPlate = RegistrationPlateFactory.getNextRegistrationPlate();
		count++;
	}

	public void accelerate(int amount) {
		speed += amount;
		if (speed > 200) {
			speed = 200;
		}
		distanceTravelled += amount;
	}

	public void brake(int amount) {
		speed -= amount;
		if (speed < 0) {
			speed = 0;
		}
	}

	public String getDetails() {
		// return("Speed: " speed " | Lane: " lane " | Distance travelled: "
		// distanceTravelled "m");
		return String.format("Speed: %d | lane: %d | Distance travelled: %dm | Plate: %s", speed, lane,
				distanceTravelled, registrationPlate.getNumber());

	}
	public static int getCount() {
	return count;
	}
	public int getDistanceTravelled() {
	return distanceTravelled;
	}
}