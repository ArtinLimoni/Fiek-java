package java_07;

//Student, StafAkademik, StafAdministrativ

public class Main2 {
    public static void main(String[] args){


    }
}
class Person{
    //id,emri,eamil
    private int id;

    private String emri;

    private String email;


    public Person(int id, String emri, String email) {
        this.id = id;
        this.emri = emri;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmri() {
        return emri;
    }

    public void setEmri(String emri) {
        this.emri = emri;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void shtypDetajet(){
        System.out.println("Id: "+this.getId());
        System.out.println("Emri: "+this.getEmri());
        System.out.println("Email: "+this.getEmail());}
}

class Student extends Person{
    //notaMesatre
    private double notaMesatare;

    public Student(int id,String emri, String email,double notaMesatare){
        super(id, emri, email);
        this.notaMesatare=notaMesatare;
    }
    public double getNotaMesatare(){
        return this.notaMesatare;
    }
    public void shtypDetajet(){
        super.shtypDetajet();
        System.out.println("Nota mesatare: "+this.notaMesatare);
    }
}

class StafiAkademik extends Person{
    //titull,subject
    private String titulli;
    private String subject;

    public StafiAkademik(int id,String emri, String email,String titulli,String subject){
        super(id, emri, email);
        this.titulli=titulli;
        this.subject=subject;
    }
    public String getTitulli(){
        return this.titulli;
    }
    public String getSubject(){
        return this.subject;
    }
    public void shtypDetajet(){
        super.shtypDetajet();
        System.out.println("Titulli: "+this.titulli);
        System.out.println("Subject: "+this.subject);
    }
}