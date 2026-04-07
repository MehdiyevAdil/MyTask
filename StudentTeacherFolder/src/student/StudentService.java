package student;

import java.util.Scanner;

public class StudentService {

    private static Student[] students;

    public static void showMenu() {
        System.out.println(" Qeydiyat ucun -1  \n Cari siyahi ucun -2");

        int operation = new Scanner(System.in).nextInt();
        if (operation == 1) {
            StudentService.register();
        } else if (operation == 2) {
            StudentService.showAll();
        } else {
            System.out.println("secim yalnisdir");
        }
    }

    public static void register() {
        System.out.println("Nece nefer telebe qebul edeceksiniz?");
        int count = new Scanner(System.in).nextInt();

        students = new Student[count];

        for (int i = 0; i < students.length; i++) {
            System.out.println((i + 1) + "-ci telebeni daxil edin:");
            students[i] = createAndFillStudent();
        }

    }

    public static void showAll() {
        if (students == null) {
            System.out.println("Siyahi bosdur: ");
        }else
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
    }

    public static void update() {
        System.out.println("Hansi telebeni deyismek isteyirsiiz:");
        showAll();
        int numb = new Scanner(System.in).nextInt();
        Student selectedStudent = students[numb];
        askAndFill(selectedStudent);
    }

    public static void delete() {
        System.out.println("Hansi telebeni sileceksiniz:");
        showAll();
        int delete = new Scanner(System.in).nextInt();
        Student[] twoStudents=new Student[students.length-1];
    }

    public static Student askAndFill(Student s) {
        System.out.println("Ad daxil edin:");
        s.setName(new Scanner(System.in).nextLine());

        System.out.println("Soyad daxil edin:");
        s.setSurname(new Scanner(System.in).nextLine());

        System.out.println("Yas daxil edin:");
        s.setAge(new Scanner(System.in).nextInt());

        System.out.println("Maas daxil edin:");
        s.setScholarship(new Scanner(System.in).nextBigDecimal());

        return s;
    }

    private static Student createAndFillStudent() {
        Student student = new Student();
        askAndFill(student);

        return student;
    }

}

