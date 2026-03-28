import java.util.Scanner;

public class Quiz {

    public static void main(String[] args) {

//        System.out.println(task7("madam")); // true
//        task9(3, 'F', true);
//        System.out.println("------");
//        task9(3, 'F', false);
//        task15();
//        String netice = task17("Java", '*', 3);
//        System.out.println(netice);
        String s = task0(2345);
        System.out.println(s);
    }

    public static String task0(int eded) {

        String[] sozler = new String[1000];

        sozler[1] = "bir";
        sozler[2] = "iki";
        sozler[3] = "uc";
        sozler[4] = "dord";
        sozler[5] = "bes";
        sozler[6] = "alti";
        sozler[7] = "yeddi";
        sozler[8] = "sekkiz";
        sozler[9] = "doqquz";

        sozler[10] = "on";
        sozler[20] = "iyirmi";
        sozler[30] = "otuz";
        sozler[40] = "qirx";
        sozler[50] = "elli";
        sozler[60] = "altmis";
        sozler[70] = "yetmis";
        sozler[80] = "seksen";
        sozler[90] = "doxsan";

        String netice = "";

        if (eded >= 1000) {
            netice += sozler[eded / 1000] + " min ";
            eded %= 1000;
        }

        if (eded >= 100) {
            netice += sozler[eded / 100] + " yuz ";
            eded %= 100;
        }

        if (eded >= 10) {
            netice += sozler[(eded / 10) * 10] + " ";
            eded %= 10;
        }

        if (eded > 0) {
            netice += sozler[eded];
        }

        return netice.trim();
    }

    static void task1() {
        System.out.println("Ededi daxil edin: ");
        int inNum = new Scanner(System.in).nextInt();
        int say = 0;
        if (inNum < 0) {
            System.out.println("Zehmet olmasa musbet eded daxil edin");
        } else {

            for (int i = 0; i <= inNum; i++) {
                say++;
                if (i % 2 == 0) {
                    System.out.println(say + "-ci: " + i);
                }
            }
        }
    }

    static void task2_1(int inNum) {
        System.out.println("Ededi daxil edin:");
        int say = 0;
        System.out.println("Netice: ");
        for (int i = 1; i <= inNum; i++) {
            if (inNum % i == 0) {
                say++;
                System.out.println(i);
            }

        }

        if (say > 2) {
            System.out.println("Saded eyil");
        } else {
            System.out.println("Sadedir");
        }
    }

    static void task2_2() {
        System.out.println("Ededi daxil edin:");
        int inNum = new Scanner(System.in).nextInt();

        int say = 0;
        System.out.println("Netice: ");
        for (int i = 1; i <= inNum; i++) {
            for (int j = 1; j <= i; j++) {

                if (j % j == 0 && j % 1 == 0) {
                    say++;
                    System.out.println(j);
                }

            }
        }
        if (say > 2) {
            System.out.println("Saded eyil");
        } else {
            System.out.println("Sadedir");
        }
    }

    static void task3_1() {

        int cem = 0;
        System.out.println("Ededi daxil edin: ");
        int eded = new Scanner(System.in).nextInt();
        while (eded > 0) {
            int reqem = eded % 10;
            cem = cem + reqem;
            eded = eded / 10;
        }

        System.out.println("Netice: " + cem);
    }

    static int task3_2() {
        System.out.println("En az iki reqemli eded daxil edin Daxil edin: ");
        String eded = new Scanner(System.in).nextLine();
        int cem = 0;
        int index = 0;

        while (index < eded.length()) {

            char simvol = eded.charAt(index);
            int reqem = Integer.parseInt(String.valueOf(simvol));
            cem = cem + reqem;
            index++;

        }
        return cem;
    }

    static void task4() {
        System.out.println("x daxil edin: ");
        int x = new Scanner(System.in).nextInt();
        System.out.println("y daxil edin: ");
        int y = new Scanner(System.in).nextInt();

        x = x * y;  // x = 35
        y = x / y;  // y = 35 / 7 = 5
        x = x / y;  // x = 35 / 5 = 7
        System.out.println("x= " + x + "\n" + "y= " + y);
    }

    static void tesk5() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ədədi daxil edin: ");
        int eded = sc.nextInt();

        int say = 0;

        if (eded == 0) {
            say = 1;
        } else {

            while (eded > 0) {
                eded = eded / 10;
                say++;
            }
        }

        System.out.println("Rəqəmlərin sayı: " + say);
    }

    static boolean task7(String metn) {

        int sol = 0;
        int sag = metn.length() - 1;

        while (sol < sag) {

            if (metn.charAt(sol) != metn.charAt(sag)) {
                return false;
            }

            sol++;
            sag--;
        }

        return true;
    }

    public static void task9(int defe, char simvol, boolean altAlta) {

        if (altAlta) {
            for (int i = 0; i < defe; i++) {
                System.out.println(simvol);
            }
        } else {
            for (int i = 0; i < defe; i++) {
                System.out.print(simvol);
            }
        }
    }

    public static void task10() {
        System.out.println("a-ni daxil edin: ");
        int a = new Scanner(System.in).nextInt();

        System.out.println("b-ni daxil edin: ");
        int b = new Scanner(System.in).nextInt();

        System.out.println("c-ni daxil edin: ");
        int c = new Scanner(System.in).nextInt();

        for (int i = a; i <= b; i++) {

            double netice = Math.pow(i, c);

            System.out.println(i + " " + c + " = " + netice);
        }
    }

    public static int task12(int reqem) {

        if (reqem > 0) {
            return 1;
        } else if (reqem < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    public static boolean task13(int a, int b, int c, int d) {

        int[] massiv = {a, b, c, d};

        for (int i = 0; i < massiv.length; i++) {

            for (int j = i + 1; j < massiv.length; j++) {

                if (massiv[i] == massiv[j]) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean task14() {
        System.out.println("a-ni daxil edin: ");
        int a = new Scanner(System.in).nextInt();

        System.out.println("b-ni daxil edin: ");
        int b = new Scanner(System.in).nextInt();

        System.out.println("c-ni daxil edin: ");
        int c = new Scanner(System.in).nextInt();

        System.out.println("d-ni daxil edin: ");
        int d = new Scanner(System.in).nextInt();

        if (a < b && b < c && c < d) {
            return true;
        } else {
            return false;
        }
    }

    static void task15() {
        System.out.println("Soz daxil edin: ");
        String soz = new Scanner(System.in).nextLine();

        System.out.println("index daxil edin: ");
        int index = new Scanner(System.in).nextInt();

        if (index > 0 && index < soz.length()) {
            System.out.println("Axdardiginiz herf: ");
            System.out.println(soz.charAt(index));
        }
    }

    public static boolean task16() {
        System.out.println("ilk sozu daxil edin: ");
        String a = new Scanner(System.in).nextLine();

        System.out.println("ikinci sozu daxil edin: ");
        String b = new Scanner(System.in).nextLine();

        return a.equals(b);
    }

    public static String task17(String s, char c, int count) {

        for (int i = 0; i < count; i++) {
            s = s + c;
        }

        return s;
    }

    public static boolean task18(String a, String b, String c) {

        if (a.contains(c) && b.contains(c)) {
            return true;
        } else {
            return false;
        }
    }

    public static void task19(String a, int begin, int end) {

        if (begin >= 0 && end <= a.length() && begin < end) {

            for (int i = begin; i < end; i++) {
                System.out.println(a.charAt(i));
            }

        } else {
            System.out.println("Yanlıs begin ve ya end deyeri");
        }
    }

    public static String task20(String a, String b) {

        if (a.length() >= b.length()) {
            return a;
        } else {
            return b;
        }
    }

    public static String task21(String s) {

        String netice = "";

        for (int i = 0; i < s.length(); i++) {

            char herf = s.charAt(i);

            if (Character.isUpperCase(herf)) {
                netice += Character.toLowerCase(herf);
            } else if (Character.isLowerCase(herf)) {
                netice += Character.toUpperCase(herf);
            } else {
                netice += herf; // boşluq və ya başqa simvol dəyişməsin
            }
        }

        return netice;
    }//??

    public static String task22(String s) {

        s = s.trim();   // baş və son boşluqları sil

        String[] arr = s.split(" ");  // boşluğa görə böl

        String netice = "";

        for (int i = 0; i < arr.length; i++) {

            if (!arr[i].equals("")) {   // boş elementləri keç
                netice += arr[i] + " "; // söz + 1 boşluq əlavə et
            }
        }

        return netice.trim();  // sondakı artıq boşluğu sil
    }

    public static int task6_1(int n) {

        if (n < 0) {
            return -1;
        }

        int result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    public static int task6_2(int n) {
        if (n < 0) {
            System.out.println("menfi eded olmaz");
        }

        if (n == 0 || n == 1) {
            return 1;
        }

        return n * task6_2(n - 1);
    }

    public static boolean task8(int eded) {

        if (eded < 0) return false;

        int originalEded = eded;
        int tersEded = 0;

        while (eded != 0) {
            int sonReqem = eded % 10;          // son rəqəm
            tersEded = tersEded * 10 + sonReqem;
            eded /= 10;                        // son rəqəmi sil
        }

        return originalEded == tersEded;
    }

    public static int task23(int[] massiv, int sonEded) {

        int gozlenilenCem = sonEded * (sonEded + 1) / 2;  // 1-dən n-ə qədər cəm
        int faktikiCem = 0;

        for (int i = 0; i < massiv.length; i++) {
            faktikiCem += massiv[i];
        }

        return gozlenilenCem - faktikiCem;  // fərq = çatışmayan ədəd
    }

}
