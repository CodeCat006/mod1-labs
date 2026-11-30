package lab6;
import java.awt.Color;

public class Shape {
public int x, y, w, h;
private int dirX, dirY;
public static int worldW;
public static int worldH;
private ShapeType shapeType;
private Color color;
public Shape (int x, int y, int w, int h, int dirX, int dirY, ShapeType shapeType, Color color) {
	this.x = x;
			this.y = y;
			this.w = w;
			this.h = h;
			this.dirX = dirX;
			this.dirY = dirY;
			this.shapeType = shapeType;
			this.color = color;
}
public Color getColor() {
	return color;
}
public Shape(int x, int y, int w) {
	this(x, y, w, w, 1, 1, ShapeType.Oval, Color.BLACK);
}
public ShapeType getShapeType() {
return shapeType;
}


public static void setWorld(int w, int h) {
	worldW = w;
	worldH = h;
}
public void move() {
	x = (x + dirX);
	y = (y + dirY);
	
	if (x < 0) {
		x = 0;
		dirX = -dirX;
	}
	if (y < 0) {
		y = 0;
		dirY = -dirY;
	}
	if (x > worldW - w) {
		x = worldW - w;
		dirX = -dirX;
	}
	if (y > worldH - h) {
		y = worldH - h;
		dirY = -dirY;
	}
}
}
