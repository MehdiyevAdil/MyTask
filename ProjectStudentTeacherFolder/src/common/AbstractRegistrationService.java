package common;

import java.util.Scanner;

public abstract class AbstractRegistrationService<T extends EducationMember> {

    protected abstract T[] getArray();

    protected abstract void setArray(T[] array);

    protected abstract T[] createArray(int length);

    protected abstract T createAndFill();

    protected abstract void askAndFill(T object);

    public abstract void showMenu();

    public void register() {
        T[] oldArray = getArray();

        T[] longerArr = createArray(oldArray.length + 1);

        for (int i = 0; i < oldArray.length; i++) {
            longerArr[i] = oldArray[i];
        }

        T newObject = createAndFill();

        longerArr[longerArr.length - 1] = newObject;

        setArray(longerArr);
    }

    public void showAll() {
        T[] array = getArray();

        if (array == null || array.length == 0) {
            System.out.println("Siyahi bosdur");
            return;
        }

        for (int i = 0; i < array.length; i++) {
            System.out.println(i + ". " + array[i]);
        }
    }

    public void update() {
        System.out.println("Deyismek istediyiniz melumati secin:");
        showAll();

        int index = new Scanner(System.in).nextInt();

        T selectedObject = getArray()[index];

        askAndFill(selectedObject);
    }

    public void delete() {
        System.out.println("Silmek istediyiniz melumati secin:");
        showAll();

        int index = new Scanner(System.in).nextInt();

        T[] oldArray = getArray();

        T[] deletedArray = createArray(oldArray.length - 1);

        int j = 0;

        for (int i = 0; i < oldArray.length; i++) {
            if (i == index) {
                continue;
            }

            deletedArray[j] = oldArray[i];
            j++;
        }

        setArray(deletedArray);
    }
}