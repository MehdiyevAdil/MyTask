import java.util.Scanner;

public class CalclateTaskClass {
    public static void main() {

    }

    public static double topla(double a, double b) {
        return a + b;
    }

    public static double cixma(double a, double b) {
        return a - b;
    }

    public static double vurma(double a, double b) {
        return a * b;
    }

    public static double bolme(double a, double b) {
        return a / b;
    }


    public static double Calculate() {
        System.out.println("ilk ededi daxil edin: ");
        double a = new Scanner(System.in).nextDouble();

        System.out.println("ikinci  ededi daxil edin: ");
        double b = new Scanner(System.in).nextDouble();

        System.out.println("ilk ededi daxil edin: + - / * ");
        char em = new Scanner(System.in).nextLine().charAt(0);
        double cavab = 0;
        switch (em) {
            case '+' -> {
                cavab = a + b;
            }

            case '-' -> {
                cavab = a + b;
            }

            case '/' -> {
                if (b == 0) {
                    System.out.println("0-ra bolmek mumkun deyil");
                } else
                    cavab = a / b;
            }
            case '*' -> {
                cavab = a + b;
            }

            default -> {
                System.out.println("Yalnis emeliyyat daxil etdiniz");
            }
        }
        return cavab;
    }

}