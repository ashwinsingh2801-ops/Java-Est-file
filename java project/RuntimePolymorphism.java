import java.util.Scanner;
abstract class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    abstract void displayDetails();
}
class Student extends Person {
    String course;

    Student(String name, int age, String course) {
        super(name, age);
        this.course = course;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}
class Teacher extends Person {
    String subject;

    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Teacher Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Subject: " + subject);
    }
}

public class RuntimePolymorphism {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter type (student/teacher): ");
        String type = sc.nextLine().toLowerCase();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine(); 

        Person person; 

        if (type.equals("student")) {
            System.out.print("Enter course: ");
            String course = sc.nextLine();
            person = new Student(name, age, course);
        } else if (type.equals("teacher")) {
            System.out.print("Enter subject: ");
            String subject = sc.nextLine();
            person = new Teacher(name, age, subject);
        } else {
            System.out.println("Invalid type entered!");
            sc.close();
            return;
        }
        person.displayDetails();

        sc.close();
    }
}
