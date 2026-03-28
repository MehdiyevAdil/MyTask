public class Human {
    private String name;
    private String surname;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }
    public void foo() {
        System.out.println("foo is Human");
    }
    @Override
    public String toString() {
        return getClass().getName()+" " + " name=" + name;
    }

}
