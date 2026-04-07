package maintenancesos;

import java.math.BigDecimal;

public class MaintenancePersonnel {
    private String name;
    private String Surname;
    private int age;
    private BigDecimal salary;
    private int ATS;

    public MaintenancePersonnel() {

    }

    public MaintenancePersonnel(String name, String surname, int age, BigDecimal salary, int ATS) {
        this.name = name;
        Surname = surname;
        this.age = age;
        this.salary = salary;
        this.ATS = ATS;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return Surname;
    }

    public void setSurname(String surname) {
        Surname = surname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public int getATS() {
        return ATS;
    }

    public void setATS(int ATS) {
        this.ATS = ATS;
    }

    @Override
    public String toString() {
        return name + " " + Surname + " " + " " + age + " " + salary + " " + ATS;
    }
}
