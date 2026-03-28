import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        System.out.println("enter name:");
        String name=new Scanner(System.in).nextLine();

        System.out.println("enter Surname:");
        String surname=new Scanner(System.in).nextLine();

        Human a=new Human(name,surname);
        System.out.println(a.getName());
        System.out.println(a.getSurname());

        System.out.println(a);




















//        System.out.println("Abonenetin sayini daxil edin: ");
//        int olcu =new Scanner(System.in).nextInt();
//        Human[] arr = new Human[olcu];
//
//        fillArray(arr);
//        printArray(arr);
    }
    static void fillArray(Human[] arr) {

        for (int i = 0; i < arr.length; i++) {
            Human a = new Human();
            System.out.println("Ad daxil edin:");
            a.setName(new Scanner(System.in).nextLine());

            System.out.println("Soy adi daxil edin:");
            a.setSurname(new Scanner(System.in).nextLine());
            arr[i] = a;
        }
    }

    static void printArray(Human[] arr) {
        System.out.println("Netice:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].getName());
            System.out.println(arr[i].getSurname());
        }
    }
}


