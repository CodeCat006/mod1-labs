package lab13;

public class EmployeeManagement {

	public static void main(String[] args) {
		Manager manager = new Manager("George", "Manager");
		Employee emp1 = new Employee("James", "Administrator");
		Employee emp2 = new Employee("John", "Treasurer");

		manager.addEmployee(emp1);
		manager.addEmployee(emp2);

		SkilledWorker worker = new SkilledWorker("Alex", "Software Developer");
		worker.addSkill("Java");
		worker.addSkill("SQL");
		worker.addSkill("HTML");
		manager.addEmployee(worker);
		System.out.println(manager.getInfo());

	}

}
