class MyClass {
    public String publicVar = "Public - accessible everywhere";
    private String privateVar = "Private - accessible only in this class";
    protected String protectedVar = "Protected - accessible in subclass & same package";
    String defaultVar = "Default - accessible in same package";

    public void showAll() {
        System.out.println("From same class:");
        System.out.println("  public:    " + publicVar);
        System.out.println("  private:  " + privateVar);
        System.out.println("  protected: " + protectedVar);
        System.out.println("  default: " + defaultVar);
    }
}

class SubClass extends MyClass {
    public void showAccess() {
        System.out.println("\nFrom subclass:");
        System.out.println("  public:    " + publicVar);
        System.out.println("  protected: " + protectedVar);
        System.out.println("  default: " + defaultVar);
        // System.out.println(privateVar); // ERROR: not accessible
    }
}

public class Main {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.showAll();

        SubClass sub = new SubClass();
        sub.showAccess();

        System.out.println("\nAccess Summary:");
        System.out.println("| Modifier | Class | Package | Subclass | World |");
        System.out.println("|---------|-------|---------|---------|-------|");
        System.out.println("| public  |  ✓   |   ✓    |    ✓    |   ✓   |");
        System.out.println("| protected|  ✓   |   ✓    |    ✓    |   ✗   |");
        System.out.println("| default |  ✓   |   ✓    |    ✗    |   ✗   |");
        System.out.println("| private |  ✓   |   ✗    |    ✗    |   ✗   |");
    }
}