//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        RegisterService<String> stringRegisterService = new RegisterService<>();
        stringRegisterService.update("Salamlar");
        //stringRegisterService.delete(35);


        RegisterService<Integer> integerRegisterService = new RegisterService<>();

    }


}