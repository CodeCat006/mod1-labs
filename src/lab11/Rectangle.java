package lab11;

import java.awt.Color;
import java.awt.Point;

public class Rectangle extends Shape {
	private double sideA;
	private double sideB;

	public Rectangle(Color colour, Point position, double sideA, double sideB) {
		super(colour, position);
		this.sideA = sideA;
		this.sideB = sideB;
	}

	public double getArea() {
		return sideA * sideB;
	}

	public double getCircumference() {
		return 2 * (sideA + sideB);
	}

	public String getCharacteristics() {
		return String.format(
				"Side A: %.2f | Side B: %.2f | Area: %.2f | Circumference %.2f | Colour: %s | Position: (%d, %d)",
				sideA, sideB, getArea(), getCircumference(), getColor(), getPosition().x, getPosition().y);

	}
}
