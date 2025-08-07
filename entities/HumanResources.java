package entities;
import java.util.List;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class HumanResources {

    public void salaryAssignment(NewEmployees employee) {
        if (employee.getPosition().equalsIgnoreCase("qa")) {
            employee.setSalary(5000.0);
            JOptionPane.showMessageDialog(null, "QA position has a remuneration of " + String.format("%.2f R$ ", employee.getSalary()));
        } if (employee.getPosition().equalsIgnoreCase("backend developer")) {
            employee.setSalary(4500.0);
            JOptionPane.showMessageDialog(null, "Backend developer position has a remuneration of " + String.format("%.2f R$ ", employee.getSalary()));
        } if (employee.getPosition().equalsIgnoreCase("project manager")) {
            employee.setSalary(12000.0);
            JOptionPane.showMessageDialog(null, "Project manager has a remuneration of " + String.format("%.2f R$" , employee.getSalary()));
        }
    }

    private List<NewEmployees> employees = new ArrayList<>();

    public void registerEmployees() {
        int quantity = 0;
        boolean entradaValida = false;
        while (!entradaValida) {
            try {
                quantity = Integer.parseInt(JOptionPane.showInputDialog("Enter a quantity the new employees: "));
                if (quantity >0) {
                    entradaValida = true;
                } else {
                    JOptionPane.showMessageDialog(null, "Please, enter a quantity bigger 0");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid enter, try again.");
            }
        }
        for (int i = 0; i<quantity; i++){
            JOptionPane.showMessageDialog(null, "Registering employee #" + (i +1));
            NewEmployees employee = new NewEmployees();
            employees.add(employee);

        }
    }

    public void showAllEmployees() {
        for (NewEmployees emp: employees){
            emp.infEmployee();
        }
    }
}
