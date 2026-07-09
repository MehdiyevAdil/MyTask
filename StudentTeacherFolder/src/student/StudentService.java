package student;

import java.util.Scanner;

public class StudentService {
    public void showMenu() {
        System.out.println("1- Siahiya baxin: \n" +
                "2- Qeydiyattad kecirin: \n" +
                "3- Deyisiklik etmek; \n" + "4- Silmek ucun; \n" +
                "5- Telebeye muellim teyin edin");

        int operation = new Scanner(System.in).nextInt();

        if (operation == 1) {
            //  this.showAll();
        } else if (operation == 2) {
            // this.register();
        } else if (operation == 3) {
            //this.update();
        } else if (operation == 4) {
            //this.delete();
        } else if (operation == 5) {
            //  assign();
        } else {
            System.out.println("secim yalnisdir");
        }
    }

   //Telebe yaradir askAndFill telebeni doldurur
    protected Student createAndFill() {
        Student student = new Student();
        askAndFill(student);
        return student;
    }
    //Telebenin melumatlarini doldurur
    protected void askAndFill(Student s) {
        System.out.println("Ad daxil edin:");
        s.setName(new Scanner(System.in).nextLine());
        System.out.println("Soyad daxil edin:");
        s.setSurname(new Scanner(System.in).nextLine());
        System.out.println("Yas daxil edin:");
        s.setAge(new Scanner(System.in).nextInt());
        System.out.println("Teqaud daxil edin:");
        s.setScholarship(new Scanner(System.in).nextBigDecimal());
    }


}
