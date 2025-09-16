//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;

class Worker {
    private String name;
    private double baseSalary;
    private double complement;

    public Worker(String name, double baseSalary, double complement) {
        this.name = name;
        this.baseSalary = baseSalary;
        this.complement = complement;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double getComplement() {
        return complement;
    }

    // This method encapsulates salary calculation
    public double getTotalSalary() {
        return baseSalary + complement;
    }

    // Overrides the default toString() method so that printing a Worker object
    // gives a readable string with name, base salary, complement, and total salary.
    @Override
    public String toString() {
        return String.format("Name: %s | Base Salary: %.2f | Complement: %.2f",
                name, baseSalary, complement, getTotalSalary());
    }
}

public class WorkerManagement {
    private List<Worker> workers;

    public WorkerManagement() {
        // Capacity of 100 workers
        workers = new ArrayList<>(100);
    }

    public void addWorker(Worker worker) {
        if (workers.size() < 100) {
            workers.add(worker);
        } else {
            System.out.println("Cannot add more workers. Maximum limit reached!");
        }
    }

    public double calculateGlobalTotalSalary() {
        double total = 0.0;
        for (Worker w : workers) {
            total += w.getTotalSalary();
        }
        return total;
    }

    public void listWorkers() {
        for (Worker w : workers) {
            System.out.println(w);
            System.out.println("Total Salary: " + w.getTotalSalary());
        }
    }

    public static void main(String[] args) {
        WorkerManagement wm = new WorkerManagement();

        // Example: Add 3 workers (but can go up to 100)
        wm.addWorker(new Worker("Kanwal", 3600, 1500));
        wm.addWorker(new Worker("Nehal", 9800, 400));
        wm.addWorker(new Worker("riya", 2500, 2700));

        // List workers
        wm.listWorkers();

        // Global total
        System.out.println("\nGlobal Total Salary: " + wm.calculateGlobalTotalSalary());
    }
}
