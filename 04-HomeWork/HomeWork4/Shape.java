// Shape.java
public class Shape {                    // parent / super class
    private String name;                // common field

    public Shape(String name) {         // constructor
        this.name = name;
    }

    /* ── setter & getter ── */
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    @Override
    public String toString() {          // nice textual form
        return "Shape : " + name;
    }
}
