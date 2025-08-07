package entities;

import java.util.Random;
import javax.swing.JOptionPane;

public class NewEmployees extends HumanResources{
    private String name;
    private String cpf;
    private int registrationNumber;
    private String position;
    private double salary;

    public void setName() {
        boolean entradaValida = false;
        while (!entradaValida) {
            name = JOptionPane.showInputDialog("Enter full name of employee: ");
            if (name != null && !name.isBlank()) {
                this.name = name;
                entradaValida = true;
            } else {
                JOptionPane.showMessageDialog(null, "Invalid input, please enter valid name!");
            }
        }
    }

    public String getName() {
        return name;
    }

    public void setCpf() {
        boolean entradaValida = false;
        while (!entradaValida) {
            String inputCpf = JOptionPane.showInputDialog("Enter CPF for employee: ");
            if (inputCpf != null && !inputCpf.isBlank() && inputCpf.matches("\\d{11}")) {
                this.cpf = inputCpf;
                entradaValida = true;
            } else {
                JOptionPane.showMessageDialog(null, "Enter valid CPF please");
            }
        }
    }

    public String getCpf() {
        return cpf;
    }

    public void generateRegistrationNumber() {
        Random aleatory = new Random();
        this.registrationNumber = 100000 + aleatory.nextInt(900000);
    }

    public Integer getRegistrationNumber() {
        return registrationNumber;
    }

    public void setPosition() {
        boolean entradaValida = false;
        while (!entradaValida) {
            String input = JOptionPane.showInputDialog("Enter the position: ");
            if (input != null && !input.isBlank()) {
                if (!input.equalsIgnoreCase("backend developer")
                        && !input.equalsIgnoreCase("qa")
                        && !input.equalsIgnoreCase("project manager")) {
                    JOptionPane.showMessageDialog(null, "This is an invalid position!" +
                            " The valid positions for this new batch of employees are: backend developer, qa, project manager.");
                } else {
                    this.position = input;
                    entradaValida = true;
                }
            }
        }
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public NewEmployees() {
        setName();
        setCpf();
        setPosition();
        generateRegistrationNumber();
        salaryAssignment(this);
    }

    public String infEmployee() {
        String inf = "Information of employees: \n" +
                "Name: " + getName() + "\n" +
                "CPF: " + getCpf() + "\n" +
                "Position: " + getPosition() + "\n" +
                "Salary: " + getSalary() + "\n" +
                "Number register: " + getRegistrationNumber();

                JOptionPane.showMessageDialog(null, inf);
                return inf;
    }
}
