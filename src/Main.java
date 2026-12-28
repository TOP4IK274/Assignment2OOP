import models.Employee;
import models.Person;
import models.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Employee john = new Employee("John", "Lennon", "Manager", 27045.78);
        Employee george = new Employee("George", "Harrison", "Developer", 50000);
        Student ringo = new Student("Ringo", "Starr", 2.1);
        Student paul = new Student("Paul", "McCartney", 3.5);

        ArrayList<Person> people = new ArrayList<>();
        people.add(john);
        people.add(george);
        people.add(ringo);
        people.add(paul);
        
        Collections.sort(people);
        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", person, person.getPaymentAmount());
        }
    }
}
