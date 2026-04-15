interface Printable {
    void print();
}

class Animal {
    void eat() {
        System.out.println("Eating...");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Barking...");
    }
}

class Hybrid extends Dog implements Printable {
    public void print() {
        System.out.println("Printing from Hybrid class...");
    }
}

public class HybridInheritance {
    public static void main(String[] args) {
        Hybrid h = new Hybrid();
        h.eat();
        h.bark();
        h.print();
    }
}
