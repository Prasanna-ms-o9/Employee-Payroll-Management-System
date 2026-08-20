import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Employee Payroll System - Dashboard");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("EMPLOYEE PAYROLL SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(170, 40, 400, 40);
        add(title);

        JButton addEmployee = new JButton("Add Employee");
        addEmployee.setBounds(100, 130, 200, 50);
        add(addEmployee);

        JButton viewEmployee = new JButton("View Employees");
        viewEmployee.setBounds(350, 130, 200, 50);
        add(viewEmployee);

        JButton salary = new JButton("Salary / Payslip");
        salary.setBounds(100, 220, 200, 50);
        add(salary);

        JButton logout = new JButton("Logout");
        logout.setBounds(350, 220, 200, 50);
        add(logout);

        addEmployee.addActionListener(e -> {
            new AddEmployee();
        });

        viewEmployee.addActionListener(e -> {
            new EmployeeList();
        });

        salary.addActionListener(e -> {
            new Payslip();
        });

        logout.addActionListener(e -> {

            dispose();
            new Login();
        });

        setVisible(true);
    }
}