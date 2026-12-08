package detyreligj;


public class main {
    public static void kontrolloNumrin(int numri) {
        if (numri % 2 != 0) {
            throw new IllegalArgumentException("Numri eshte tek!");
        }

        System.out.println("Numri eshte cift.");
    }

    public static void main(String[] args) {
        kontrolloNumrin(5);
    }
}