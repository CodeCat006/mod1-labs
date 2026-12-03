package lab14;

public abstract class Bird extends Animal {
public Bird (String name) {
	super(name);
	animalType = AnimalType.Bird;
}
public abstract void makeNest();
}
