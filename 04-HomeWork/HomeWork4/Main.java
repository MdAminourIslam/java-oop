// Main.java (test driver)
public class Main {
    public static void main(String[] args) {
        Square sq = new Square("MySquare", 5.0);

        System.out.println(sq);                       
        System.out.println("Area      : " + sq.area());
        System.out.println("Perimeter : " + sq.perimeter());
    }
}

