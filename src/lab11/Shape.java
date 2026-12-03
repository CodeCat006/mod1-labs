package lab11;
import java.awt.Point;
import java.awt.Color;

public abstract class Shape {
private Color colour;
private Point position;
public Shape (Color colour, Point position) {
	this.colour = colour;
	this.position = position;
}
public Color getColor() {
	return colour;
}
public Point getPosition() {
	return position;
}
public void setColour(Color colour) {
	this.colour = colour;
}
public void setPosition(Point position) {
	this.position = position;
}
}
