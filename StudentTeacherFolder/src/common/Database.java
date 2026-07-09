package common;

import student.Student;
import teacher.Teacher;

import java.io.Serializable;
//Singleton Pattern Proqram boyunca bir class-dan yalnız 1 obyekt yaradılması prinsipidir.
public class Database implements Serializable {

    public Student[] students = new Student[0];
    public Teacher[] teachers = new Teacher[0];

    private Database() {// Kənardan new Database() yaratmağa icazə vermir

    }

    public static final Database db = new Database();//Yeganə Database obyekti (Singleton)
}

