package lab16;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;

public class FileProgram {
	private static String[] readCSV(String inFile) throws IOException {
try (BufferedReader reader = new BufferedReader(new FileReader(inFile))) {
	String line = reader.readLine();
	return line.split(",");
}
	}

	public static void main(String[] args) throws IOException {
		String[] courses = readCSV("src/course.txt");
		String[] trainers = readCSV("src/trainer.txt");
		try (FileWriter writer = new FileWriter("trainersAndCourses.txt", true)) {
			writer.write(String.join(",", courses) + "\n");
			writer.write(String.join(",",  trainers) + "\n");
		}

	}

}
