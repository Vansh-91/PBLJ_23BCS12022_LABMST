import java.util.*;

class EmployeeException extends Exception {
    public EmployeeException(String msg) {
        super(msg);
    }
    public EmployeeException() {
        super("This is custom Employee Exception");
    }
}

class EmployeeManager {
    private HashMap<Integer, String> employeeMap;
    public EmployeeManager() {
        this.employeeMap = new HashMap<>();
    }
    public void addEmployee(int id, String name) {
        this.employeeMap.put(id, name);
        System.out.println("Successfully Added the Employee with ID: "+id);
    }
    public void retrieveEmployee(int id) throws EmployeeException {
        boolean found = false;
        for(Integer key: this.employeeMap.keySet()) {
            if(key == id) {
                System.out.println("Employee Retrieved Successfuly.\nEmployee ID: " + key + " Employee Name: " + this.employeeMap.get(key));
                found = true;
            }
        }
        if(!found) {
            throw new EmployeeException("Failed to retrieve Employee with the Provided ID");
        }
    }
    public void displayEmployees() throws EmployeeException {
        if(this.employeeMap.size() == 0) {
            throw new EmployeeException("No Employees in the map yet.");
        } else {
            System.out.println("Displaying Employees..\nID : Name");
            for(Integer key: this.employeeMap.keySet()) {
                System.out.println(key + " : " + this.employeeMap.get(key));
            }
        }
    }
}

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeManager empManager = new EmployeeManager();

        while(true) {
            System.out.println("Welcome to the Employee Menu");
            System.out.println("Choose one of the options below:");
            System.out.println("1. Add an Employee");
            System.out.println("2. Retrieve an Employee using ID");
            System.out.println("3. Display all Employees");
            System.out.println("4. Exit the program");
            System.out.println();

            int choice = sc.nextInt();
            switch(choice) {
                case 1:
                    try {
                        System.out.print("Enter the Employee ID: ");
                        int id = sc.nextInt();
                        System.out.print("\nEnter the name of the Employee: ");
                        String name = sc.next();
                        empManager.addEmployee(id, name);
                    } catch (ArithmeticException e) {
                        e.printStackTrace();
                    } catch(InputMismatchException e) {
                        e.printStackTrace();
                    }
                    break;
                case 2:
                    System.out.print("Enter the Employee ID: ");
                    int empId = sc.nextInt();
                    try {
                        empManager.retrieveEmployee(empId);
                    } catch (EmployeeException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        empManager.displayEmployees();
                    } catch (EmployeeException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    sc.close();
                    System.out.println("Exiting the Program...!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Entered Wrong Input Choice");
            }
        }
    }   
}