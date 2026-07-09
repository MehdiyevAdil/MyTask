package student;

import common.EducationMember;
import teacher.Teacher;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

public class Student implements Serializable, EducationMember {
    @Serial
    private static final long serialVersionUID=1L;
    private String name;
    private String surname;
    private Integer age;
    private BigDecimal scholarship;

    private Teacher[] teachers = new Teacher[0];

    public Teacher[] getTeachers() {
        return teachers;
    }

    public void setTeachers(Teacher[] teachers) {
        this.teachers = teachers;
    }

    public Student() {

    }

    public Student(String name, String surname, Integer age, BigDecimal scholarship) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.scholarship = scholarship;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public BigDecimal getScholarship() {
        return scholarship;
    }

    public void setScholarship(BigDecimal scholarship) {
        this.scholarship = scholarship;
    }

    @Override
    public String toString() {
        return name + " " + surname + " " + age + " " + scholarship;
    }
}
