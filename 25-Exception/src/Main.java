import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        try {
            registerStudent();
        } catch (RegistrationException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void registerStudent() throws RegistrationNameException, RegistrationEmailException, RegistrationAgeException {


            System.out.println("Enter name:");
            String name = new Scanner(System.in).nextLine();
            if (name.isBlank()) {
                throw new RegistrationNameException("Name cannot be Blank!");
            }
            System.out.println("Enter mail:");
            String mail = new Scanner(System.in).nextLine();
            if (mail.isBlank()) {
                throw new RegistrationEmailException("Email cannot be Blank!");
            }
            System.out.println("Enter age:");
            int age = new Scanner(System.in).nextInt();
            if (age < 18) {
                throw new RegistrationAgeException("Age must be at least 18!");
            }


    }
}