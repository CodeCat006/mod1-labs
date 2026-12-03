package lab11;
import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

public class ShapeCalculator {

	public static void main(String[] args) {
		Rectangle rectangle = new Rectangle(Color.ORANGE, new Point(10, 20), 10, 5);
		Circle circle = new Circle(Color.BLUE, new Point(30, 40), 5);
		Sphere sphere = new Sphere(Color.GREEN, new Point(50, 60), 8);
		System.out.println(rectangle.getCharacteristics());
		System.out.println(circle.getCharacteristics());
		System.out.println(sphere.getCharacteristics());
		ArrayList<Shape> shapes = new ArrayList<>();
		shapes.add(rectangle);
		shapes.add(circle);
		shapes.add(sphere);
		for (Shape shape : shapes) {
			System.out.printf("Colour: %s | Position: (%d, %d)%n",
			        shape.getColor(), shape.getPosition().x, shape.getPosition().y);
		}

	}

}
