class Animal {
    public void move() {
        System.out.println("Animal moves");
    }
}

class Fish extends Animal {
    @Override
    public void move() {
        System.out.println("Fish swims");
    }
}

class Bird extends Animal {
    @Override
    public void move() {
        System.out.println("Bird flies");
    }
}

class Dog extends Animal {
    @Override
    public void move() {
        System.out.println("Dog runs");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal[] animals = new Animal[4];
        animals[0] = new Animal();
        animals[1] = new Fish();
        animals[2] = new Bird();
        animals[3] = new Dog();

        for (Animal animal : animals) {
            animal.move();
        }

        System.out.println("\nUsing instanceof:");
        Animal myPet = new Dog();

        if (myPet instanceof Fish) {
            System.out.println("It's a Fish");
        } else if (myPet instanceof Bird) {
            System.out.println("It's a Bird");
        } else if (myPet instanceof Dog) {
            System.out.println("It's a Dog");
        } else {
            System.out.println("It's just an Animal");
        }
    }
}