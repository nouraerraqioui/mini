public class Employee{
    private String  name;
    private double salary;
    public Employee(String  name,double salary){
        this.name=name;
        this.salary=salary;
    }
 public double annualSalary(){
        return salary*12;
 }
 public void displaySalary(){
        System.out.println("Salary: " + salary);
        System.out.println("Salary annual : " + annualSalary() );

 }
 public static void main(){
        Employee e1 = new Employee("Ahmed", 1200);
        e1.displaySalary();
 }
    }