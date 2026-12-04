package lab16;
import com.google.gson.Gson;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonProgram {

	public static void main(String[] args) throws Exception {
		Gson gson = new Gson();

		String fileName = "src/customers.json";

		String content = new String(Files.readAllBytes(Paths.get(fileName)));

		Customer[] customers = gson.fromJson(content, Customer[].class);

		for (Customer customer : customers) {
			System.out.println(customer.CustomerID + " | " + customer.CompanyName);
		}
		String json = gson.toJson(customers);
		Files.writeString(Paths.get("customersOutput.json"), json);
		Files.writeString(Paths.get("singleCustomer.json"), gson.toJson(customers[0]));
		
		//System.out.println(customers[0].CustomerID);

	}

}
