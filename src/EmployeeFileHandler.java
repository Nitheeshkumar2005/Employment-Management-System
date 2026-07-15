import java.io.*;
import java.util.ArrayList;

public class EmployeeFileHandler {

    private static final String FILE_NAME = "data/employees.dat";

    // Save Employee List
    public static void saveEmployees(ArrayList<Employee> employees) {

        try {

            File folder = new File("data");

            if (!folder.exists()) {
                folder.mkdir();
            }

            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(FILE_NAME));

            out.writeObject(employees);

            out.close();

            System.out.println("\nEmployee data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error while saving employee data.");
            System.out.println(e.getMessage());

        }

    }

    // Load Employee List
    @SuppressWarnings("unchecked")
    public static ArrayList<Employee> loadEmployees() {

        ArrayList<Employee> employees = new ArrayList<>();

        try {

            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(FILE_NAME));

            employees = (ArrayList<Employee>) in.readObject();

            in.close();

            System.out.println("Employee data loaded successfully.");

        } catch (FileNotFoundException e) {

            System.out.println("No previous employee data found.");

        } catch (IOException e) {

            System.out.println("Error while loading employee data.");

        } catch (ClassNotFoundException e) {

            System.out.println("Employee class not found.");

        }

        return employees;
    }

}