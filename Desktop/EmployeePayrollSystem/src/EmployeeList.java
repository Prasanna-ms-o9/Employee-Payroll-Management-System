import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class EmployeeList extends JFrame {

    JTable table;
    DefaultTableModel model;

    public EmployeeList() {

        setTitle("Employee List");
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[]{
                "ID",
                "Employee ID",
                "Name",
                "Department",
                "Designation",
                "Basic Salary",
                "Allowance",
                "Deduction",
                "Net Salary"
        });

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel();

        JButton refreshButton =
                new JButton("Refresh");

        JButton deleteButton =
                new JButton("Delete");

        panel.add(refreshButton);
        panel.add(deleteButton);

        add(panel, BorderLayout.SOUTH);

        refreshButton.addActionListener(
                e -> loadEmployees()
        );

        deleteButton.addActionListener(
                e -> deleteEmployee()
        );

        loadEmployees();

        setVisible(true);
    }

    private void loadEmployees() {

        model.setRowCount(0);

        String sql =
                "SELECT * FROM employees ORDER BY id DESC";

        try (Connection con =
                     DatabaseConnection.getConnection();

             Statement st =
                     con.createStatement();

             ResultSet rs =
                     st.executeQuery(sql)) {

            while (rs.next()) {

                double basic =
                        rs.getDouble("basic_salary");

                double allowance =
                        rs.getDouble("allowance");

                double deduction =
                        rs.getDouble("deduction");

                double netSalary =
                        basic + allowance - deduction;

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("employee_id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        basic,
                        allowance,
                        deduction,
                        netSalary
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error:\n" + e.getMessage()
            );
        }
    }

    private void deleteEmployee() {

        int selectedRow =
                table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee."
            );

            return;
        }

        int id =
                (int) model.getValueAt(
                        selectedRow,
                        0
                );

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete this employee?",
                        "Confirm",
                        JOptionPane.YES_NO_OPTION
                );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql =
                "DELETE FROM employees WHERE id=?";

        try (Connection con =
                     DatabaseConnection.getConnection();

             PreparedStatement pst =
                     con.prepareStatement(sql)) {

            pst.setInt(1, id);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Employee Deleted Successfully!"
            );

            loadEmployees();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error:\n" + e.getMessage()
            );
        }
    }
}