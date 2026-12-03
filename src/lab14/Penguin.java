package lab14;

public class Penguin extends Bird {
public Penguin (String name) {
	super(name);
}
@Override
public void makeNest() {
	System.out.println("The Penguin makes a nest using small stones.");
}
}
