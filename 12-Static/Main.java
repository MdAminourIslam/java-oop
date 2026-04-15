
class Counter {
    private int instanceCount = 0;
    private static int staticCount = 0;

    public Counter() {
        instanceCount++;
        staticCount++;
    }

    public void showCounts() {
        System.out.println("Instance count: " + instanceCount);
    }

    public static void showStaticCount() {
        System.out.println("Static count: " + staticCount);
    }
}

class Student {
    private String name;
    private static String school = "Java High School";

    private static int totalStudents = 0;

    public Student(String name) {
        this.name = name;
        totalStudents++;
    }

    public String getName() {
        return name;
    }

    public static String getSchool() {
        return school;
    }

    public static void setSchool(String school) {
        Student.school = school;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Static Variables ===");
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        c1.showCounts();
        c2.showCounts();
        c3.showCounts();
        Counter.showStaticCount();

        System.out.println("\n=== Static Methods (no object needed) ===");
        System.out.println("School: " + Student.getSchool());

        System.out.println("\n=== Creating Students ===");
        Student s1 = new Student("Alice");
        Student s2 = new Student("Bob");
        Student s3 = new Student("Charlie");

        System.out.println("Student 1: " + s1.getName());
        System.out.println("Student 2: " + s2.getName());
        System.out.println("Student 3: " + s3.getName());
        System.out.println("Total students: " + Student.getTotalStudents());

        System.out.println("\n=== Changing static school ===");
        Student.setSchool("Code Academy");
        System.out.println("New school: " + Student.getSchool());
    }
}