package lab14;

public class Penguin extends Bird implements Swimmable{
public Penguin (String name) {
	super(name);
}
@Override
public void makeNest() {
	System.out.println("The Penguin makes a nest using small stones.");
}
@Override
public void move() {
    System.out.println("Moving like a Penguin");
}
@Override
public void swim() {
    System.out.println("Swimming like a Pengiun!");
}
}
