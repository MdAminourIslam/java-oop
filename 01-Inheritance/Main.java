class A {
    public int y = 1;
}

class B extends A {
    public int x = 2;
}

class C extends A {
    public int x = 3;
}

public class Main {
    public static void main(String[] args) {
        B myObj = new B();
        System.out.println(myObj.x);  // Output: 2
        System.out.println(myObj.y);       // Output: 1
    }
}
