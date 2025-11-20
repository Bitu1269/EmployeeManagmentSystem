import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if (!Auth.login(user, pass)) {
            System.out.println("❌ Login Failed!");
            return;
        }

        System.out.println("✔ Login Successful!");

        while (true) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Update Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Generate Salary Slip");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    sc.nextLine();
                    System.out.print("ID: "); int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Department: "); String dept = sc.nextLine();
                    System.out.print("Salary: "); double sal = sc.nextDouble();

                    Employee e = new Employee(id, name, dept, sal);

                    EmployeeDAO.addEmployee(e, user);
                    break;

                case 2:
                    EmployeeDAO.display();
                    break;

                case 3:
                    System.out.print("Employee ID: ");
                    int uid = sc.nextInt();
                    System.out.print("New Salary: ");
                    double ns = sc.nextDouble();
                    EmployeeDAO.updateSalary(uid, ns, user);
                    break;

                case 4:
                    System.out.print("Employee ID: ");
                    int did = sc.nextInt();
                    EmployeeDAO.deleteEmployee(did, user);
                    break;

                case 5:
                    System.out.print("Employee ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Month-Year (e.g. Jan-2025): ");
                    String my = sc.nextLine();

                    ArrayList<Employee> list = EmployeeDAO.load();
                    for (Employee emp : list) {
                        if (emp.getId() == sid) {
                            SalarySlipUtil.generateSlip(emp, my);
                            break;
                        }
                    }
                    break;

                case 6:
                    System.out.println("✔ Exiting...");
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}
