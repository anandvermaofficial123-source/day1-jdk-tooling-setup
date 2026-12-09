interface Worker {
    void work();
}

class Employee implements Worker {

    private String name;

    Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void work() {
        System.out.println(name + " is working");
    }
}

class Manager extends Employee {

    Manager(String name) {
        super(name);
    }

    @Override
    public void work() {
        System.out.println(getName() + " is managing the team");
    }
}

public class main {

    public static void main(String[] args) {

        Employee emp = new Employee("Anand");
        Employee mgr = new Manager("Rahul");

        emp.work();
        mgr.work();

    }
}