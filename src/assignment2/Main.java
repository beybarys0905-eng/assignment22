package assignment2;

import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        Employee e2 = new Employee("Bake", "Bakendi", "teacher", 27045);
        Employee e1 = new Employee("Sake", "Sakendi", "programmer", 50000.0);

        Student s1 = new Student("Make", "Makenski", 2.50);
        Student s2 = new Student("Batyrkhan", "Manarbek", 3.80);

        ArrayList<Person> people = new ArrayList<Person>();
        people.add(e1);
        people.add(e2);
        people.add(s1);
        people.add(s2);

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            double money = p.getPaymentAmount();
            String formattedMoney = String.format("%.2f", money);
            System.out.println(p.toString() + " earns " + formattedMoney + " tenge");
        }
    }
}
