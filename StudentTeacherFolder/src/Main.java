import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Student s = new Student();

        System.out.println("Ad daxil edin:");
        s.setName(new Scanner(System.in).nextLine());

        System.out.println("Soyad daxil edin:");
        s.setSurname(new Scanner(System.in).nextLine());

        System.out.println("yas daxil edin:");
        s.setAge(new Scanner(System.in).nextInt());

        System.out.println("Maas daxil edin:");
        s.setScholarship(new Scanner(System.in).nextBigDecimal());
        System.out.println(s.getName()+" "+s.getSurname()+" "+s.getAge()+" "+s.getScholarship());
    }

}
