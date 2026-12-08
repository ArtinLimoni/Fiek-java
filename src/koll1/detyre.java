
package koll1;

public class detyre {

    public static void main(String[] args) {

        Punetori objektPunetori = new Punetori();

        objektPunetori.setIDpunetorit("1234567890");
        objektPunetori.setEmri("Artin");
        objektPunetori.setMbiemri("Limoni");
        objektPunetori.setPaga(500);

        System.out.println("ID e punetorit: " + objektPunetori.getIDpunetorit());
        System.out.println("Emri: " + objektPunetori.getEmri());
        System.out.println("Mbiemri: " + objektPunetori.getMbiemri());
        System.out.println("Paga: " + objektPunetori.getPaga() + " EUR");
    }
}

class Punetori {

    private String IDpunetorit;
    private String emri;
    private String mbiemri;
    private int paga;

    public String getIDpunetorit() {
        return IDpunetorit;
    }

    public void setIDpunetorit(String IDpunetorit) {
        if (IDpunetorit != null && IDpunetorit.length()<10) {
            this.IDpunetorit = IDpunetorit;
        }
    }

    public String getEmri() {
        return emri;
    }

    public void setEmri(String emri) {
        if (emri != null && !emri.isBlank()) {
            this.emri = emri;
        }
    }

    public String getMbiemri() {
        return mbiemri;
    }

    public void setMbiemri(String mbiemri) {
        if (mbiemri != null && !mbiemri.isBlank()) {
            this.mbiemri = mbiemri;
        }
    }

    public int getPaga() {
        return paga;
    }

    public void setPaga(int paga) {
        if (paga >= 350) {
            this.paga = paga;
        }
    }
}
