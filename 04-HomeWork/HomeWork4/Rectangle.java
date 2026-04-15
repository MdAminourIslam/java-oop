// Rectangle.java
public class Rectangle extends Shape {
    private double side1;
    private double side2;

    /* constructor */
    public Rectangle(String name, double side1, double side2) {
        super(name);            // call Shape-constructor
        this.side1 = side1;
        this.side2 = side2;
    }

    /* setters & getters */
    public void setSide1(double side1) { this.side1 = side1; }
    public void setSide2(double side2) { this.side2 = side2; }
    public double getSide1()           { return side1; }
    public double getSide2()           { return side2; }

    /* area & perimeter */
    public double area()       { return side1 * side2; }
    public double perimeter()  { return 2 * (side1 + side2); }

    @Override
    public String toString() {
        return super.toString() +
               String.format(" | Rectangle %.2f x %.2f", side1, side2);
    }
}
