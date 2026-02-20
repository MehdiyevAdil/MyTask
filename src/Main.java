import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    /* Bir  array yarad sayini daxil edin sonra icini doldur ve print et sonra bu prosesi methodlar daxilinde et  */
    static void main() {
     int result=   factorial(5);
        System.out.println("eded daxil edin: "+result);

    }

    static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}

