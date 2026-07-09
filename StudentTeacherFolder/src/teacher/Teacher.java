package teacher;

import java.io.Serializable;
import java.math.BigDecimal;

public class Teacher implements Serializable {
    private static final long serialVersionUID = 1L; // Serialization zamanı class uyğunluğunu yoxlayır
    private String name;
    private String surnamename;
    private Integer age;//Null saxlayir waper class
    private BigDecimal scholarship;//pul və maliyyə hesablamalarında yüksək dəqiqlik

    //Constructors
    public Teacher() {

    }

    public Teacher(String name, String surnamename, Integer age, BigDecimal scholarship) {
        this.name = name;
        this.surnamename = surnamename;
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

    public String getSurnamename() {
        return surnamename;
    }

    public void setSurnamename(String surnamename) {
        this.surnamename = surnamename;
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
