package lab17;

import java.util.HashMap;

public class Course {
	private String courseName;
	private HashMap<Student, Integer> students = new HashMap<>();

	public Course(String courseName) {
		this.courseName = courseName;
	}

	public void addStudent(Student s, int grade) {
		students.put(s, grade);
	}

	public void printStudentList() {
		System.out.println(courseName);

		for (Student s : students.keySet()) {
			System.out.println(s.getDetails() + " - " + students.get(s));
		}
	}
}
