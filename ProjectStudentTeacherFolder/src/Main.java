import common.FIleService;
import student.StudentService;
import teacher.TeacherService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        FIleService.read();

        StudentService studentService = new StudentService();
        TeacherService teacherService = new TeacherService();

        while (true) {

            System.out.println(
                    "\nMENU\n" +
                            "1- Student menu\n" +
                            "2- Teacher menu\n" +
                            "0- Exit");

            int mainMenu = new Scanner(System.in).nextInt();

            if (mainMenu == 1) {
                studentService.showMenu();
                FIleService.write();

            } else if (mainMenu == 2) {
                teacherService.showMenu();
                FIleService.write();

            } else if (mainMenu == 0) {
                FIleService.write();
                System.out.println("MENU dan cixdiniz");
                return;

            } else {
                System.out.println("Secim yalnisdir");
            }
        }
    }
}