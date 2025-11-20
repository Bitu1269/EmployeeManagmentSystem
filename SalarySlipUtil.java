import java.io.*;

public class SalarySlipUtil {

    public static void generateSlip(Employee e, String monthYear) {
        String filename = "SalarySlip_" + e.getId() + "_" + monthYear + ".txt";

        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("-------- SALARY SLIP --------");
            pw.println("Employee ID: " + e.getId());
            pw.println("Name       : " + e.getName());
            pw.println("Department : " + e.getDepartment());
            pw.println("Month-Year : " + monthYear);
            pw.println("------------------------------");
            pw.println("Basic Salary: " + e.getSalary());
            double pf = e.getSalary() * 0.12;
            double tax = e.getSalary() * 0.10;
            double net = e.getSalary() - pf - tax;
            pw.println("PF (12%): " + pf);
            pw.println("Tax (10%): " + tax);
            pw.println("Net Salary: " + net);
            pw.println("------------------------------");

            System.out.println("✔ Salary Slip Generated: " + filename);

        } catch (Exception ex) {
            System.out.println("Error generating slip.");
        }
    }
}
