import java.time.LocalDate;
import java.time.Period;

class Person {
    private final String firstName;
    private final String lastName;
    private final String dateOfBirth;
    private final double height;
    private final double weight;

    Person(String firstName, String lastName, String dateOfBirth, double height, double weight) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.height = height;
        this.weight = weight;
    }

    public String getName(Person person) {
        return firstName + " " + lastName;
    }

    public int getAge(Person person) {
        LocalDate birthDate = LocalDate.parse(dateOfBirth);
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("Anna", "Andersson", "1981-05-14", 1.68, 62.5);
        Person person2 = new Person("Erik", "Johansson", "1994-11-02", 1.82, 79.0);
        Person person3 = new Person("Sara", "Nilsson", "1968-08-23", 1.71, 66.0);

        printInfo(person1);
        printInfo(person2);
        printInfo(person3);
    }

    private static void printInfo(Person person) {
        System.out.println("Namn: " + person.getName(person));
        System.out.println("Ålder: " + person.getAge(person) + " år");
    }
}