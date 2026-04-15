class Person {
    private String name;
    private int age;

    public Person() {
        this("Unknown", 0);
    }

    public Person(String name) {
        this(name, 0);
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Student extends Person {
    private int grade;

    public Student() {
        super();
        this.grade = 0;
    }

    public Student(String name, int age, int grade) {
        super(name, age);
        this.grade = grade;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Grade: " + grade);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Using this() for chaining ===");
        Person p1 = new Person();
        Person p2 = new Person("Alice");
        Person p3 = new Person("Bob", 25);

        p1.display();
        p2.display();
        p3.display();

        System.out.println("\n=== Using super() to call parent ===");
        Student s1 = new Student("Charlie", 20, 10);
        s1.display();
    }
}