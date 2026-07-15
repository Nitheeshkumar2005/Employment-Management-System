import java.util.ArrayList;
import java.util.HashMap;

public class EmployeeReportGenerator {

    // Display Salary Statistics
    public static void generateSalaryReport(ArrayList<Employee> employees) {

        if (employees.isEmpty()) {
            System.out.println("\nNo employee records available.");
            return;
        }

        double totalSalary = 0;
        double highestSalary = employees.get(0).getSalary();
        double lowestSalary = employees.get(0).getSalary();

        Employee highestPaid = employees.get(0);
        Employee lowestPaid = employees.get(0);

        for (Employee emp : employees) {

            totalSalary += emp.getSalary();

            if (emp.getSalary() > highestSalary) {
                highestSalary = emp.getSalary();
                highestPaid = emp;
            }

            if (emp.getSalary() < lowestSalary) {
                lowestSalary = emp.getSalary();
                lowestPaid = emp;
            }
        }

        double averageSalary = totalSalary / employees.size();

        System.out.println("\n========== SALARY REPORT ==========");
        System.out.println("Total Employees : " + employees.size());
        System.out.printf("Total Salary    : ₹%.2f%n", totalSalary);
        System.out.printf("Average Salary  : ₹%.2f%n", averageSalary);
        System.out.printf("Highest Salary  : ₹%.2f (%s)%n",
                highestPaid.getSalary(),
                highestPaid.getName());

        System.out.printf("Lowest Salary   : ₹%.2f (%s)%n",
                lowestPaid.getSalary(),
                lowestPaid.getName());
    }

    // Department-wise Report
    public static void generateDepartmentReport(ArrayList<Employee> employees) {

        if (employees.isEmpty()) {
            System.out.println("\nNo employee records available.");
            return;
        }

        HashMap<String, Integer> departmentCount = new HashMap<>();

        for (Employee emp : employees) {

            String department = emp.getDepartment();

            departmentCount.put(
                    department,
                    departmentCount.getOrDefault(department, 0) + 1
            );
        }

        System.out.println("\n====== DEPARTMENT REPORT ======");

        for (String dept : departmentCount.keySet()) {

            System.out.println(
                    dept + " : " + departmentCount.get(dept) + " Employee(s)"
            );
        }
    }

}