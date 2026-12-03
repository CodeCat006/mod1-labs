package lab14;

public class Duck extends Bird {
public Duck (String name) {
	super(name);
}
@Override
public void makeNest() {
	System.out.println("The duck makes a nest with twigs and feathers.");
}
}
