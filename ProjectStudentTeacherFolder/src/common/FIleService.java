package common;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class FIleService {

    public static void write() {

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("db.txt"))) {

            out.writeObject(Database.db);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void read() {

        try (ObjectInputStream in =new ObjectInputStream(new FileInputStream("db.txt"))) {

            Database db = (Database) in.readObject();

            Database.db.students = db.students;
            Database.db.teachers = db.teachers;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}