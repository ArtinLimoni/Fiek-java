package java_01;

public class ushtrime01 {
    public static void main(String[] args){
        Student filan= new Student("2026-05-193" , "Filan Fisteku" , 10 ,"filan@gmail.com");

        filan.shtypDetajet();
    }

}
class Student{
    String id;
    String emri;
    int mosha;
    String email;
    Student(String id, String emri, int mosha, String email){
        this.id=id;
        this.emri=emri;
        this.mosha=mosha;
        this.email=email;
    }
    void shtypDetajet(){
        System.out.println("Id: "+this.id);
        System.out.println("Emri: "+this.emri);
        System.out.println("Mosha: "+this.mosha);
        System.out.println("Email: "+this.email);
    }
}