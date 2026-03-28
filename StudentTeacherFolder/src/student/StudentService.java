package student;

import java.util.Scanner;

public class StudentService {
    public static Student createAndFillStudent() {
        Student s = new Student();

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

    public static void register() {
        System.out.println("Nece nefer telebe qebul edeceksiniz?");
        int count = new Scanner(System.in).nextInt();

        Student[] arr = new Student[count];

        for (int i = 0; i < arr.length; i++) {
            System.out.println((i + 1) + "-ci telebeni daxil edin:");
            arr[i] = createAndFillStudent();
        }

    }
}
