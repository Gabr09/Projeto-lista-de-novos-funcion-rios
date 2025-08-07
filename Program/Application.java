package Program;
import entities.HumanResources;
import entities.NewEmployees;

public class Application {
    public static void main(String[] args) {
        HumanResources hr = new HumanResources();
        hr.registerEmployees();
        hr.showAllEmployees();
    }
}
