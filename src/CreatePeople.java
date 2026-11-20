import java.util.ArrayList;
import java.util.Scanner;

public class CreatePeople {

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Teacher("John", "Smith", 43, "Cybersecurity", 10));
        people.add(new StudentAPP("Blake", "Anderson", 23, "Art", "Senior", "blake.anderson@students.unwsp.edu"));
        people.add(new Person("Tim", "Hornmen", 78));
        people.add(new Person("Bella", "Johnson", 42));

        int count = 1;

        for (Person p : people) {
            String line = "Person " + count + ": " + p.getFirstName() + " " + p.getLastName()
                    + ", age " + p.getAge() + " " + p.getOccupation();

            count++;
            System.out.println(line);
        }

    }
}
