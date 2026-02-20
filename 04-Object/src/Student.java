import java.util.Scanner;

public class Student {
    public static String country;
    public String name;
    public String surname;
    public int age;
    static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;

        }
        return n * factorial(n - 1);
    }

    static void main() {
        Student a = new Student();
        a.name = "Adil";
        a.surname = "Mehdiyev";
        a.age = 31;
        country = "Azerbaijan";
        System.out.println("Qeydfiyyatda olan telebe: "+
                "\nAd: " + a.name +
                "\nSoyad: " + a.surname +
                "\nYas: " + a.age +
                "\nMilliyet: " + country);


        System.out.println("Factoriali daxil edin:");
        int result = factorial(new Scanner(System.in).nextInt());
        System.out.println("factorialin neticesi:  " + result);

    }


}
