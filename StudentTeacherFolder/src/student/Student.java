package student;

import java.io.Serializable;
import java.math.BigDecimal;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L; // Serialization zamanı class uyğunluğunu yoxlayır
    private String name;
    private String surname;
    private Integer age;//Null saxlayir waper class
    private BigDecimal scholarship;//pul və maliyyə hesablamalarında yüksək dəqiqlik


    //Constructors
    public Student() {
    }
    public Student(String name, String surnamename, Integer age, BigDecimal scholarship) {
        this.name = name;
        this.surname = surnamename;
        this.age = age;
        this.scholarship = scholarship;
    }


    //Get Set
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

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public BigDecimal getScholarship() {
        return scholarship;
    }

    public void setScholarship(BigDecimal scholarship) {
        this.scholarship = scholarship;
    }
}
