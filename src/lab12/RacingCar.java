package lab12;

public class RacingCar extends Car {
private String driver;
private int turboFactor;
public RacingCar(String model, int speed, String driver, int turboFactor) {
	super(model, speed);
	this.driver = driver;
	this.turboFactor = turboFactor;
}
public String getDriver() {
	return driver;
}
public int getTurboFactor() {
	return turboFactor;
}
public void setDriver(String driver) {
	this.driver = driver;
}
public void setTurboFactor(int turboFactor) {
	this.turboFactor = turboFactor;
}
@Override
public void accelerate(int seconds) {
	super.accelerate(seconds);
	int currentSpeed = getSpeed();
	currentSpeed = currentSpeed * turboFactor;
	setSpeed(currentSpeed);
}

}
