package lab12;

public class Car {
private String model;
private int speed;
public Car(String model, int speed) {
	this.model = model;
	this.speed = speed;
}
public String getModel() {
	return model;
}
public int getSpeed() {
	return speed;
}
public void setModel(String model) {
	this.model = model;
}
public void setSpeed(int speed) {
	this.speed = speed;
}
public void getToSixty() {
	speed = 60;
}
public void accelerate(int seconds) {
	speed += seconds * 5;
}
}
