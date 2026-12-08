package lab17;
import java.util.ArrayList;


public class Main {

	public static void main(String[] args) {
		ArrayList<Course> courses = new ArrayList<>();
		Course course1 = new Course("Java");
		Course course2 = new Course("SQL");
		
		courses.add(course1);
		courses.add(course2);
		
		Student student1 = new Student("Alex", "alex@example.com", "S001");
		Student student2 = new Student("Grace", "grace@example.com", "S002");
		Student student3 = new Student("James", "james@example.com", "S003");
		
		course1.addStudent(student1, 85);
		course2.addStudent(student1, 92);
		course1.addStudent(student2, 78);
		course2.addStudent(student2, 69);
		course1.addStudent(student3, 94);
		course2.addStudent(student3, 81);
		
		for (Course c : courses) {
			c.printStudentList();
		}

	}

}
