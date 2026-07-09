package student;

import common.AbstractRegistrationService;
import common.Database;
import teacher.Teacher;

import java.io.Serializable;
import java.util.Scanner;

public class StudentService extends AbstractRegistrationService<Student> implements Serializable {

    @Override
    public void showMenu() {
        System.out.println("1- Siahiya baxin: \n" +
                "2- Qeydiyattad kecirin: \n" +
                "3- Deyisiklik etmek; \n" +
                "4- Silmek ucun; \n" +
                "5- Telebeye muellim teyin edin");

        int operation = new Scanner(System.in).nextInt();

        if (operation == 1) {
            this.showAll();
        } else if (operation == 2) {
            this.register();
        } else if (operation == 3) {
            this.update();
        } else if (operation == 4) {
            this.delete();
        } else if (operation == 5) {
            assign();
        } else {
            System.out.println("secim yalnisdir");
        }
    }

    @Override
    protected Student[] getArray() {
        return Database.db.students;
    }

    @Override
    protected void setArray(Student[] array) {
        Database.db.students = array;
    }

    @Override
    protected Student[] createArray(int length) {
        return new Student[length];
    }

    @Override
    protected Student createAndFill() {
        Student student = new Student();
        askAndFill(student);
        return student;
    }

    public void assign() {
        System.out.println("Telebe secin:");
        showAll();

        Student selectedStudent =
                Database.db.students[new Scanner(System.in).nextInt()];

        System.out.println("Muellim secin:");

        for (int i = 0; i < Database.db.teachers.length; i++) {
            System.out.println(i + ". " + Database.db.teachers[i]);
        }

        Teacher selectedTeacher =
                Database.db.teachers[new Scanner(System.in).nextInt()];

        selectedTeacher.assignStudent(selectedStudent);
    }

    @Override
    protected void askAndFill(Student s) {
        System.out.println("Ad daxil edin:");
        s.setName(new Scanner(System.in).nextLine());

        System.out.println("Soyad daxil edin:");
        s.setSurname(new Scanner(System.in).nextLine());

        System.out.println("Yas daxil edin:");
        s.setAge(new Scanner(System.in).nextInt());

        System.out.println("Maas daxil edin:");
        s.setScholarship(new Scanner(System.in).nextBigDecimal());
    }
}