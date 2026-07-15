import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class EmployeeManagementSystem {

    private static ArrayList<Employee> employees = EmployeeFileHandler.loadEmployees();
    private static HashMap<String, Employee> employeeMap = new HashMap<>();

    private static Scanner scanner = new Scanner(System.in);

    static {
        for (Employee emp : employees) {
            employeeMap.put(emp.getId(), emp);
        }
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Reports");
            System.out.println("7. Save Employees");
            System.out.println("8. Load Employees");
            System.out.println("9. Exit");
            System.out.print("Enter your choice : ");

            try {

                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        viewEmployees();
                        break;

                    case 3:
                        searchEmployee();
                        break;

                    case 4:
                        updateEmployee();
                        break;

                    case 5:
                        deleteEmployee();
                        break;

                    case 6:
                        generateReports();
                        break;

                    case 7:
                        EmployeeFileHandler.saveEmployees(employees);
                        break;

                    case 8:
                        employees = EmployeeFileHandler.loadEmployees();
                        employeeMap.clear();

                        for (Employee emp : employees) {
                            employeeMap.put(emp.getId(), emp);
                        }

                        break;

                    case 9:
                        EmployeeFileHandler.saveEmployees(employees);
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice.");

                }

            } catch (NumberFormatException e) {

                System.out.println("Enter numbers only.");

                choice = 0;
            }

        } while (choice != 9);

    }

    private static void addEmployee() {

        try {

            System.out.print("Employee ID : ");
            String id = scanner.nextLine();

            if (employeeMap.containsKey(id)) {

                System.out.println("Employee ID already exists.");
                return;

            }

            System.out.print("Name : ");
            String name = scanner.nextLine();

            System.out.print("Department : ");
            String department = scanner.nextLine();

            System.out.print("Position : ");
            String position = scanner.nextLine();

            System.out.print("Salary : ");
            double salary = Double.parseDouble(scanner.nextLine());

            System.out.print("Join Date (dd-MM-yyyy) : ");
            String date = scanner.nextLine();

            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

            Employee employee = new Employee(
                    id,
                    name,
                    department,
                    position,
                    salary,
                    sdf.parse(date)
            );

            employees.add(employee);
            employeeMap.put(id, employee);

            System.out.println("Employee Added Successfully.");

        } catch (NumberFormatException e) {

            System.out.println("Invalid Salary.");

        } catch (ParseException e) {

            System.out.println("Invalid Date Format.");

        }

    }

    private static void viewEmployees() {

        if (employees.isEmpty()) {

            System.out.println("No Employees Found.");
            return;

        }

        System.out.printf("%-8s %-18s %-15s %-18s %-12s %-12s\n",
                "ID",
                "NAME",
                "DEPARTMENT",
                "POSITION",
                "SALARY",
                "JOIN DATE");

        System.out.println("-------------------------------------------------------------------------------");

        for (Employee emp : employees) {

            System.out.println(emp);

        }

    }

    private static void searchEmployee() {

        System.out.println("\n1.Search by ID");
        System.out.println("2.Search by Name");
        System.out.println("3.Search by Department");

        System.out.print("Choice : ");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {

            case 1:

                System.out.print("Enter ID : ");

                String id = scanner.nextLine();

                Employee emp = employeeMap.get(id);

                if (emp != null)

                    System.out.println(emp);

                else

                    System.out.println("Employee Not Found.");

                break;

            case 2:

                System.out.print("Enter Name : ");

                String name = scanner.nextLine().toLowerCase();

                for (Employee e : employees) {

                    if (e.getName().toLowerCase().contains(name))

                        System.out.println(e);

                }

                break;

            case 3:

                System.out.print("Enter Department : ");

                String dept = scanner.nextLine().toLowerCase();

                for (Employee e : employees) {

                    if (e.getDepartment().toLowerCase().contains(dept))

                        System.out.println(e);

                }

                break;

            default:

                System.out.println("Invalid Choice.");

        }
    }
    private static void updateEmployee() {

        System.out.print("Enter Employee ID to Update : ");
        String id = scanner.nextLine();

        Employee emp = employeeMap.get(id);

        if (emp == null) {

            System.out.println("Employee Not Found.");
            return;

        }

        try {

            System.out.print("New Name : ");
            emp.setName(scanner.nextLine());

            System.out.print("New Department : ");
            emp.setDepartment(scanner.nextLine());

            System.out.print("New Position : ");
            emp.setPosition(scanner.nextLine());

            System.out.print("New Salary : ");
            emp.setSalary(Double.parseDouble(scanner.nextLine()));

            System.out.println("Employee Updated Successfully.");

        } catch (NumberFormatException e) {

            System.out.println("Invalid Salary.");

        }

    }

    private static void deleteEmployee() {

        System.out.print("Enter Employee ID to Delete : ");
        String id = scanner.nextLine();

        Employee emp = employeeMap.get(id);

        if (emp == null) {

            System.out.println("Employee Not Found.");
            return;

        }

        employees.remove(emp);
        employeeMap.remove(id);

        System.out.println("Employee Deleted Successfully.");

    }

    private static void generateReports() {

        System.out.println("\n========== REPORT MENU ==========");
        System.out.println("1. Salary Report");
        System.out.println("2. Department Report");
        System.out.print("Enter Choice : ");

        try {

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:

                    EmployeeReportGenerator.generateSalaryReport(employees);
                    break;

                case 2:

                    EmployeeReportGenerator.generateDepartmentReport(employees);
                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } catch (NumberFormatException e) {

            System.out.println("Enter Valid Number.");

        }

    }

}
