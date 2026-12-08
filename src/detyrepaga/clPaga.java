package detyrepaga;


import java.util.Scanner;
import java.util.Locale;

public class clPaga {

    // Dy variabla statike
    static final double KONTRIBUTI = 0.05;
    static final double PRAGU_I_PARE = 80.0;

    private double pagaBruto;

    // Konstruktori
    public clPaga(double pagaBruto) {
        this.pagaBruto = pagaBruto;
    }

    // 1. Kontributi i punetorit
    public double kontributiPunetorit() {
        return pagaBruto * KONTRIBUTI;
    }

    // 2. Kontributi i punedhenesit
    public double kontributiPunedhenesit() {
        return pagaBruto * KONTRIBUTI;
    }

    // 3. Paga e tatueshme
    public double pagaTatueshme() {
        return pagaBruto - kontributiPunetorit();
    }

    // 4. Tatimi ne page
    public double tatimiNePage() {
        double paga = pagaTatueshme();
        double tatimi = 0;

        if (paga > PRAGU_I_PARE) {
            tatimi += (Math.min(paga, 250) - 80) * 0.04;
        }

        if (paga > 250) {
            tatimi += (Math.min(paga, 450) - 250) * 0.08;
        }

        if (paga > 450) {
            tatimi += (paga - 450) * 0.10;
        }

        return tatimi;
    }

    // 5. Paga neto
    public double pagaNeto() {
        return pagaTatueshme() - tatimiNePage();
    }

    // Main
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        System.out.print("Shkruani pagen bruto: ");
        double paga = input.nextDouble();

        // Krijimi i objektit
        clPaga p = new clPaga(paga);

        // Paraqitja e rezultateve
        System.out.println("\n--- LLOGARITJA E PAGES ---");

        System.out.printf("Paga bruto: %.2f EUR%n", paga);
        System.out.printf("Kontributi i punetorit: %.2f EUR%n",
                p.kontributiPunetorit());

        System.out.printf("Kontributi i punedhenesit: %.2f EUR%n",
                p.kontributiPunedhenesit());

        System.out.printf("Paga e tatueshme: %.2f EUR%n",
                p.pagaTatueshme());

        System.out.printf("Tatimi ne page: %.2f EUR%n",
                p.tatimiNePage());

        System.out.printf("Paga neto: %.2f EUR%n",
                p.pagaNeto());

        input.close();
    }
}
