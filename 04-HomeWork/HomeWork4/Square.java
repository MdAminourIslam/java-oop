// Square.java
public class Square extends Rectangle {

    public Square(String name, double side) {
        // both sides are the same for a square
        super(name, side, side);
    }

    @Override
    public String toString() {
        return super.toString().replace("Rectangle", "Square");
    }
}

