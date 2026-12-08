
package challenge;

import java.util.ArrayList;

// Kamera - 5 euro per ore
// Regjistruesi i audios - 6 euro per xhirim
// Drita e studios - 4 euro per dy oret e para, pastaj 2 euro per cdo ore shtese

public class detyre3 {

    public static void main(String[] args) {

        Studio studio1 = new Studio("StudioPr", "Prishtine");

        // Oferta e pare - 3 ore
        studio1.addEquipment(new kamera());
        studio1.addEquipment(new RegjistruesiIAudios());
        studio1.addEquipment(new DritaEStudios());

        System.out.println("Kostoja e xhirimit:");
        studio1.oferta(3);
        System.out.println("========================");
        // Oferta e dyte - 8 ore
        Studio studio2 = new Studio("StudioGl", "Gjilan");

        studio2.addEquipment(new kamera());
        studio2.addEquipment(new RegjistruesiIAudios());
        studio2.addEquipment(new DritaEStudios());

        System.out.println("Kostoja e xhirimit:");
        studio2.oferta(8);
    }
}

class pajisjet {
    public float cost(int hours) {
        return 0;
    }
    public String getName() {
        return "Pajisja";
    }
}

class kamera extends pajisjet {
    @Override
    public float cost(int hours) {
        return hours * 5;
    }
    @Override
    public String getName() {
        return "Kamera";
    }
}

class RegjistruesiIAudios extends pajisjet {
    @Override
    public float cost(int hours) {
        return 6;
    }
    @Override
    public String getName() {
        return "Regjistruesi i audios";
    }
}

class DritaEStudios extends pajisjet {

    @Override
    public float cost(int hours) {
        if (hours <= 2) {
            return hours * 4;
        } else {
            return 8 + (hours - 2) * 2;
        }
    }

    @Override
    public String getName() {
        return "Drita e studios";
    }
}

class Studio {

    private String emri;
    private String adresa;
    private ArrayList<pajisjet> pajisjet;

    public Studio(String emri, String adresa) {
        this.emri = emri;
        this.adresa = adresa;
        this.pajisjet = new ArrayList<>();
    }

    public String getEmri() {
        return emri;
    }

    public void setEmri(String emri) {
        this.emri = emri;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public ArrayList<pajisjet> getPajisjet() {
        return pajisjet;
    }

    public void addEquipment(pajisjet pajisja) {
        this.pajisjet.add(pajisja);
    }

    public void oferta(int hours) {
        float amount = 0;
        for (pajisjet e : this.pajisjet) {
            amount += e.cost(hours);
            System.out.println(e.getName() + " - " + e.cost(hours) + " euro");
        }

        System.out.println("Gjithsej - " + amount + " euro");
    }
}
