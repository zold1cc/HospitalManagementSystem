package Hospital;

public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0.0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = Person.isValidText(specialization) ? specialization.trim() : "Not assigned";
        this.salary = isValidSalary(salary) ? salary : 0.0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public void setSpecialization(String specialization) {
        if (Person.isValidText(specialization)) {
            this.specialization = specialization.trim();
        }
    }

    public void setSalary(double salary) {
        if (isValidSalary(salary)) {
            this.salary = salary;
        }
    }

    private boolean isValidSalary(double value) {
        return Double.isFinite(value) && value >= 0.0;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Doctor #" + id + "] " + getName()
                + ", age=" + getAge()
                + ", specialization='" + specialization + "'"
                + ", salary=" + salary);
    }

    @Override
    public String toString() {
        return "Doctor{id=" + id + ", name='" + getName() + "', age=" + getAge()
                + ", specialization='" + specialization + "', salary=" + salary + "}";
    }
}
