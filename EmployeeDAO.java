import java.io.*;
import java.util.*;

public class EmployeeDAO {

    private static final String FILE_NAME = "employees.txt";

    // Load employees from file
    public static ArrayList<Employee> load() {
        ArrayList<Employee> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                int id = Integer.parseInt(p[0]);
                String name = p[1];
                String dept = p[2];
                double salary = Double.parseDouble(p[3]);

                list.add(new Employee(id, name, dept, salary));
            }
        } catch (Exception ignored) { }

        return list;
    }

    // Save employees to file
    public static void save(List<Employee> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Employee e : list) pw.println(e.toString());
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    // Add employee
    public static void addEmployee(Employee e, String user) {
        ArrayList<Employee> list = load();
        list.add(e);
        save(list);
        LogUtil.log(user, "Added Employee " + e.getId());
        System.out.println("✔ Employee Added!");
    }

    // Display all
    public static void display() {
        ArrayList<Employee> list = load();
        if (list.isEmpty()) {
            System.out.println("No Employees.");
            return;
        }

        System.out.println("\nID\tName\tDepartment\tSalary");
        for (Employee e : list) {
            System.out.println(e.getId() + "\t" + e.getName() + "\t" + e.getDepartment() + "\t" + e.getSalary());
        }
    }

    // Update salary
    public static void updateSalary(int id, double salary, String user) {
        ArrayList<Employee> list = load();

        for (Employee e : list) {
            if (e.getId() == id) {
                e.setSalary(salary);
                save(list);
                LogUtil.log(user, "Updated Salary for " + id);
                System.out.println("✔ Salary Updated!");
                return;
            }
        }

        System.out.println("Employee not found.");
    }

    // Delete employee
    public static void deleteEmployee(int id, String user) {
        ArrayList<Employee> list = load();
        boolean removed = list.removeIf(e -> e.getId() == id);

        if (removed) {
            save(list);
            LogUtil.log(user, "Deleted Employee " + id);
            System.out.println("✔ Employee Deleted!");
        } else {
            System.out.println("Employee not found.");
        }
    }
}
