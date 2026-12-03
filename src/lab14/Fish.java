package lab14;

public class Fish extends Animal implements Swimmable{
public Fish (String name) {
	super(name);
	animalType = AnimalType.Fish;
}
@Override
public void swim() {
    System.out.println("Swimming like a fish!");
}
public void move() {
	System.out.println("Moving like a fish!");
}
}
