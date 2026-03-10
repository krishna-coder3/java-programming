public class Employee {

    private int salary;





    
    private int overtime;
    private int rate;

    // Constructor
    public Employee(int salary, int overtime, int rate) {
        this.salary = salary;
        this.overtime = overtime;
        this.rate = rate;
    }

    // Method to calculate wage
    public int getWage() {
        return salary + (overtime * rate);
    }

    // Main method
    public static void main(String[] args) {
        Employee emp1 = new Employee(5000, 10, 500);
        System.out.println(emp1.getWage());
    }
}