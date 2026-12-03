import java.util.*;
import java.util.concurrent.*;

class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void increaseSalary(double percent) {
        salary += salary * percent / 100;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Salary: ₹" + salary;
    }
}

class EmployeeTask implements Runnable {
    private Employee employee;

    public EmployeeTask(Employee employee) {
        this.employee = employee;
    }

    @Override
    public void run() {
        employee.increaseSalary(10);
        System.out.println(
                Thread.currentThread().getName() +
                        " updated -> " + employee
        );
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", 50000));
        employees.add(new Employee(102, "Amit", 60000));
        employees.add(new Employee(103, "Priya", 55000));
        employees.add(new Employee(104, "Sneha", 70000));

        System.out.println("Original Employee List:");
        employees.forEach(System.out::println);

        employees.sort(
                (e1, e2) ->
                        Double.compare(e2.getSalary(), e1.getSalary())
        );

        System.out.println("\nSorted By Salary:");
        employees.forEach(System.out::println);

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        for (Employee emp : employees) {
            executor.execute(new EmployeeTask(emp));
        }

        executor.shutdown();

        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }

        System.out.println("\nFinal Employee Data:");
        employees.forEach(System.out::println);

        Optional<Employee> highestPaid =
                employees.stream()
                        .max(Comparator.comparing(Employee::getSalary));

        highestPaid.ifPresent(emp ->
                System.out.println("\nHighest Paid Employee: " + emp)
        );
    }
}