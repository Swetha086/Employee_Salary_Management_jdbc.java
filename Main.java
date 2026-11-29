public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        Employee e1 = new Employee(
            101, "Swetha", "Developer", 30000, "CSE"
        );

        Employee e2 = new Employee(
            102, "Keerthana", "Tester", 25000, "Testing"
        );

        Employee e3 = new Employee(
            103, "Pranay", "Manager", 50000, "HR"
        );

        // Insert employees
        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);

        // Search employee
        System.out.println("\nSearching Employee:");

        dao.searchEmployee(101);

        // Update salary using employee ID
        System.out.println("\nUpdating Salary:");

        dao.updateSalary(101, 40000);

        // Update salary using percentage increment
        System.out.println("\nIncrementing Salary:");

        dao.updateSalary(102, 10, true);

        // Display updated employee details
        System.out.println("\nUpdated Employee Details:");

        dao.searchEmployee(101);
        dao.searchEmployee(102);
    }
}