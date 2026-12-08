package koll1;

import java.util.ArrayList;

public class detyra5 {
    public static void main(String[] args) {
        Studenti studenti = new Studenti("2025-05-110", "Artin");
        ProvimeTePerfunduara p1 = new ProvimeTePerfunduara("Programim ne Java", 3, 70);
        ProvimeTePerfunduara p2 = new ProvimeTePerfunduara("Matematike Diskrete", 3, 90);
        ProvimPaPerfunduar p3 = new ProvimPaPerfunduar("Baza te Dhenave", 3, 2);
        studenti.getProvimets().add(p1);
        studenti.getProvimets().add(p2);
        studenti.getProvimets().add(p3);
        studenti.shtypDetajet();
        studenti.provimetEArdhshme();
        System.out.println("Nota mesatare: " + studenti.notaMesatare());
    }
}

class Studenti {
    private String ID;
    private String emri;
    private ArrayList<Provimet>provimets;

    Studenti(String ID, String emri) {
        this.ID = ID;
        this.emri = emri;
        this.provimets=new ArrayList<>();
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getEmri() {
        return emri;
    }

    public void setEmri(String emri) {
        this.emri = emri;
    }

    public ArrayList<Provimet> getProvimets() {
        return provimets;
    }

    public void setProvimets(ArrayList<Provimet> provimets) {
        this.provimets = provimets;
    }
    public void shtypDetajet(){
        System.out.println("ID: " + ID);
        System.out.println("Emri: " + emri);
        System.out.println("--- PROVIMET ---");
        for (Provimet p : provimets) {
            System.out.println("Lenda: " + p.getLenda());
            System.out.println("Semestri: " + p.getSemestri());
            if (p instanceof ProvimeTePerfunduara) {
                System.out.println("Piket: " + ((ProvimeTePerfunduara)p).getPiket());
                System.out.println("Nota: " + LlogaritNoten.getNota(((ProvimeTePerfunduara)p).getPiket()));
            } else if (p instanceof ProvimPaPerfunduar) {
                System.out.println("Numri i paraqitjeve: " + ((ProvimPaPerfunduar) p).getNumriParaqitjeve());
            }
            System.out.println("-------------------");
        }
    }
    public void provimetEArdhshme(){
        System.out.println("--- PROVIMET E ARDHSHME ---");
        boolean kaProvime = false;
        for (Provimet p : provimets) {
            if (p instanceof ProvimPaPerfunduar) {
                System.out.println("Lenda: " + p.getLenda());
                System.out.println("Semestri: " + p.getSemestri());
                System.out.println("Paraqitjet: " +( (ProvimPaPerfunduar) p).getNumriParaqitjeve());
                kaProvime = true;
            }
    }}
    public float notaMesatare(){
        int count=0;
        float sum=0.0f;
        for(Provimet p:provimets){
            if(p instanceof ProvimeTePerfunduara){
                int nota= LlogaritNoten.getNota(((ProvimeTePerfunduara)p).getPiket());
                if(nota>5){
                    count++;
                    sum+=nota;
                }
            }
        }
        return sum/count;
    }
}
class Provimet{
    private String Lenda;
    private int semestri;

    public Provimet(String lenda, int semestri) {
        Lenda = lenda;
        this.semestri = semestri;
    }

    public String getLenda() {
        return Lenda;
    }

    public int getSemestri() {
        return semestri;
    }
}
class ProvimeTePerfunduara extends Provimet{
     private int piket;
     ProvimeTePerfunduara(String Lenda, int semestri, int piket){
         super(Lenda,semestri);
         this.piket=piket;
     }
     public int getPiket(){
         return piket;
     }
}
class ProvimPaPerfunduar extends Provimet{

    private int numriParaqitjeve;
    ProvimPaPerfunduar(String Lenda, int semestri, int numriParaqitjeve) {
        super(Lenda, semestri);
        this.numriParaqitjeve = numriParaqitjeve;
    }
    int getNumriParaqitjeve() {
        return numriParaqitjeve;
    }



}

class LlogaritNoten{
    private LlogaritNoten(){};

    public static int getNota(int piket){
        if (piket>=90){
            return 10;}
        else if (piket>=80) {
            return 9;
        } else if(piket>=70){
            return 8;
        } else if (piket>=60){
            return 7;
        } else if(piket>=50){
            return 6;
        }
        else {
            return 5;
        }
    }
}