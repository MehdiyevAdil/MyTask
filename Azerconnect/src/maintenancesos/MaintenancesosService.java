package maintenancesos;

import java.util.Scanner;

public class MaintenancesosService {

    private static MaintenancePersonnel[] person;

    public static void showMenu() {
        System.out.println("1- Siahiya baxin: \n" +
                "2- Qeydiyattad kecirin: \n");
        int option = new Scanner(System.in).nextInt();
        if (option == 1) {
            showAll();
        } else if (option == 2) {
            register();
        }
    }

    public static void register() {
        System.out.println("Nece eded emekdas daxil edeceksiniz: ");
        int count = new Scanner(System.in).nextInt();

        person = new MaintenancePersonnel[count];
        for (int i = 0; i < person.length; i++) {
            System.out.println((i + 1) + "-ci Emekdasi daxil edin: ");
            person[i] = createAndFillPersonnel();
        }
    }

    public static void showAll() {
        if (person == null) {
            System.out.println("Siyahi bosdur...");
        } else {
            System.out.println("Umumi siyahi: ");
            for (int i = 0; i < person.length; i++) {
                System.out.println((i + 1) + "-ci emekdas:" + person[i]);
            }
        }
    }

    public static MaintenancePersonnel askAndFill(MaintenancePersonnel mp) {
        System.out.println("Ad daxil edin: ");
        mp.setName(new Scanner(System.in).nextLine());

        System.out.println("Soyad daxil edin: ");
        mp.setSurname(new Scanner(System.in).nextLine());

        System.out.println("Yas daxil edin: ");
        mp.setAge(new Scanner(System.in).nextInt());

        System.out.println("Maas daxil edin: ");
        mp.setSalary(new Scanner(System.in).nextBigDecimal());

        System.out.println("ATS daxil edin: ");
        mp.setATS(new Scanner(System.in).nextInt());

        return mp;
    }

    private static MaintenancePersonnel createAndFillPersonnel() {
        MaintenancePersonnel mp = new MaintenancePersonnel();
        askAndFill(mp);
        return mp;
    }
}

