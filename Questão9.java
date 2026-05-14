public class Questão9 {

    public static void main(String[] args) {
        int x = 12;
        int y = -9;

        int temp = x;
        x = y;
        y = temp;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}