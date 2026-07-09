package teacher;

import common.AbstractRegistrationService;
import common.Database;

import java.io.Serializable;
import java.util.Scanner;

public class TeacherService extends AbstractRegistrationService<Teacher> implements Serializable {

    @Override
    public void showMenu() {
        System.out.println("1- Siahiya baxin: \n" +
                "2- Qeydiyyatdan kecirin: \n" +
                "3- Deyisiklik etmek; \n" +
                "4- Silmek ucun; \n");

        int operation = new Scanner(System.in).nextInt();

        if (operation == 1) {
            this.showAll();
        } else if (operation == 2) {
            this.register();
        } else if (operation == 3) {
            this.update();
        } else if (operation == 4) {
            this.delete();
        } else {
            System.out.println("secim yalnisdir");
        }
    }

    @Override
    protected Teacher[] getArray() {
        return Database.db.teachers;
    }

    @Override
    protected void setArray(Teacher[] array) {
        Database.db.teachers = array;
    }

    @Override
    protected Teacher[] createArray(int length) {
        return new Teacher[length];
    }

    @Override
    protected Teacher createAndFill() {
        Teacher teacher = new Teacher();
        askAndFill(teacher);
        return teacher;
    }

    @Override
    protected void askAndFill(Teacher t) {
        System.out.println("Ad daxil edin:");
        t.setName(new Scanner(System.in).nextLine());

        System.out.println("Soyad daxil edin:");
        t.setSurname(new Scanner(System.in).nextLine());

        System.out.println("Yas daxil edin:");
        t.setAge(new Scanner(System.in).nextInt());

        System.out.println("Maas daxil edin:");
        t.setSalary(new Scanner(System.in).nextBigDecimal());
    }
}