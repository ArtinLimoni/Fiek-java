package detyreligj;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class leximifajllit {

    public static void lexoFajllin(String emri)
            throws FileNotFoundException {

        File fajlli = new File(emri);
        Scanner sc = new Scanner(fajlli);

        while (sc.hasNextLine()) {
            String rreshti = sc.nextLine();
            System.out.println(rreshti);
        }

        sc.close();
    }

    public static void main(String[] args) {

        try {
            lexoFajllin("teksti.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Fajlli nuk u gjet!");
        }
    }
}