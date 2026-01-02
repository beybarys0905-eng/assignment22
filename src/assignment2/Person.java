package assignment2;

public abstract class Person implements Payable, Comparable<Person> {

    private static int nextId = 1;

    private final int id;
    private String name;
    private String surname;

    public Person() {
        this.id = nextId;
        nextId = nextId + 1;

        this.name = "Noname";
        this.surname = "Nosurname";
    }

    public Person(String name, String surname) {
        this.id = nextId;
        nextId = nextId + 1;

        this.name = name;
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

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

    public String getPosition() {
        return "Student";
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }
}
