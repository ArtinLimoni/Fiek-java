package java_04;

class Studenti{
  private  String name;
    private int age;
    private double gpa;

   private Studenti(String name,int age,double gpa){
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }
    public static Studenti getInstance(String name,int age,double gpa){
       if(age<18||age>50){
           return null;
       }
       if(gpa<6||gpa>10){
           return null;
       }
       return new Studenti(name,age,gpa);
    }

    void Display(){
        System.out.println("Name " + this.name);
        System.out.println("Age " + this.age);
        System.out.println("Gpa " + this.gpa);
    }

  public String getName(){
        return this.name;
  }

    public double getGpa() {
        return this.gpa;
    }

    public int getAge() {
        return this.age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if(age<18|| age>50){
            return;
        }
        this.age = age;
    }

    public void setGpa(double gpa) {
        if(gpa>=6 && gpa<=10){
        this.gpa = gpa;}
    }
}

public class Main {
    public static void main(String[] args){
        Studenti student1 = Studenti.getInstance("Filan Fisteku",20,8.8);
        if(student1==null){
            System.out.println("Object is not created!");
            return;
        }
        student1.Display();
        student1.setAge(-100);
        student1.setAge(21);
        student1.setGpa(250);
        student1.setGpa(9.2);
        student1.Display();
//        multifikatoret e qasjes:private,public,protected,default


    }
}
