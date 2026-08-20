import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddEmployee extends JFrame {

    JTextField employeeIdField;
    JTextField nameField;
    JTextField departmentField;
    JTextField designationField;
    JTextField basicSalaryField;
    JTextField allowanceField;
    JTextField deductionField;

    public AddEmployee() {

        setTitle("Add Employee");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("ADD EMPLOYEE");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(160, 20, 250, 40);
        add(title);

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setBounds(50, 90, 150, 25);
        add(idLabel);

        employeeIdField = new JTextField();
        employeeIdField.setBounds(200, 90, 200, 25);
        add(employeeIdField);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 130, 150, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(200, 130, 200, 25);
        add(nameField);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(50, 170, 150, 25);
        add(deptLabel);

        departmentField = new JTextField();
        departmentField.setBounds(200, 170, 200, 25);
        add(departmentField);

        JLabel designationLabel = new JLabel("Designation:");
        designationLabel.setBounds(50, 210, 150, 25);
        add(designationLabel);

        designationField = new JTextField();
        designationField.setBounds(200, 210, 200, 25);
        add(designationField);

        JLabel basicLabel = new JLabel("Basic Salary:");
        basicLabel.setBounds(50, 250, 150, 25);
        add(basicLabel);

        basicSalaryField = new JTextField();
        basicSalaryField.setBounds(200, 250, 200, 25);
        add(basicSalaryField);

        JLabel allowanceLabel = new JLabel("Allowance:");
        allowanceLabel.setBounds(50, 290, 150, 25);
        add(allowanceLabel);

        allowanceField = new JTextField();
        allowanceField.setBounds(200, 290, 200, 25);
        add(allowanceField);

        JLabel deductionLabel = new JLabel("Deduction:");
        deductionLabel.setBounds(50, 330, 150, 25);
        add(deductionLabel);

        deductionField = new JTextField();
        deductionField.setBounds(200, 330, 200, 25);
        add(deductionField);

        JButton saveButton = new JButton("SAVE EMPLOYEE");
        saveButton.setBounds(150, 400, 200, 40);
        add(saveButton);

        JButton clearButton = new JButton("CLEAR");
        clearButton.setBounds(150, 460, 200, 40);
        add(clearButton);

        saveButton.addActionListener(e -> saveEmployee());

        clearButton.addActionListener(e -> clearFields());

        setVisible(true);
    }

    private void saveEmployee() {

        String employeeId = employeeIdField.getText();
        String name = nameField.getText();
        String department = departmentField.getText();
        String designation = designationField.getText();

        try {

            double basicSalary =
                    Double.parseDouble(basicSalaryField.getText());

            double allowance =
                    Double.parseDouble(allowanceField.getText());

            double deduction =
                    Double.parseDouble(deductionField.getText());

            String sql =
                    "INSERT INTO employees " +
                    "(employee_id,name,department,designation," +
                    "basic_salary,allowance,deduction) " +
                    "VALUES (?,?,?,?,?,?,?)";

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, employeeId);
            pst.setString(2, name);
            pst.setString(3, department);
            pst.setString(4, designation);
            pst.setDouble(5, basicSalary);
            pst.setDouble(6, allowance);
            pst.setDouble(7, deduction);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Employee Added Successfully!"
            );

            clearFields();

            pst.close();
            con.close();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter valid salary values."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error:\n" + e.getMessage()
            );
        }
    }

    private void clearFields() {

        employeeIdField.setText("");
        nameField.setText("");
        departmentField.setText("");
        designationField.setText("");
        basicSalaryField.setText("");
        allowanceField.setText("");
        deductionField.setText("");
    }
}