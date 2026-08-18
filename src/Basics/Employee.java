package Basics;

public class Employee {
    private String name;
    private int id;
    private int salary;
    Employee(String n , int i , int s) {
        if(salary>=0 && salary <=10000000) {
            this.salary = s;
        }
        else {
            System.out.println("Invalid salary!");
        }
        this.id = i;
        this.name = n;
    }
    public void getName(){
        System.out.println("Name is:"+this.name);
    }public void getSalary(){
        System.out.println("Salary is:"+this.salary);
    }public void getId(){
        System.out.println("Id is:"+this.id);
    }
}

class Test1 {
    public static void main(String[]args) {
        Employee e1 = new Employee("Abhee",107,70000);
        e1.getName();
        e1.getId();
        e1.getSalary();
        Employee e2 = new Employee("Raju",110,20000000);
        e2.getName();
        e2.getId();
        e2.getSalary();
    }
}