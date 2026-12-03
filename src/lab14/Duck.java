package lab14;

public class Duck extends Bird implements Flyable, Swimmable {
public Duck (String name) {
	super(name);
}
@Override
public void makeNest() {
	System.out.println("The duck makes a nest with twigs and feathers.");
}
@Override
public void move() {
    System.out.println("Moving like a Duck!");
}
@Override
public void fly() {
    System.out.println("Flying like a Duck!");
}

@Override
public void swim() {
    System.out.println("Swimming like a Duck!");
}
}
