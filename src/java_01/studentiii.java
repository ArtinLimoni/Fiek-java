package java_01;

public class studentiii {
    public static void main(String[] args){
        Studenti s1=new Studenti();
        s1.emri="Filan";
        s1.departamenti="EAR";
        s1.notaMesatare=9.7;
        s1.universiteti="UKZ";
        s1.shtypDetajet();
    }

}
class Studenti{
    String emri;
    double notaMesatare;
    String departamenti;
    static String universiteti="UP";
    void shtypDetajet(){
        System.out.println("Emri: "+this.emri);
        System.out.println("Nota mesatare: "+this.notaMesatare);
        System.out.println("Departamenti: "+this.departamenti);
        System.out.println("Universiteti: "+Studenti.universiteti);
    }
}