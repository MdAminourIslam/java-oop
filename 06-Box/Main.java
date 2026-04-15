public class Main {
    public static void main(String[] args) {
        BoxWeight box1 = new BoxWeight(5.0, 6.0, 7.0, 0);

        BoxWeight box2 = new BoxWeight(box1);

        System.out.println(box1.volume());
        System.out.println(box2.volume());

    }
}
