package gabimi;

public class Main {
    public static void main(String[] args){
        shtypHeresin(10,0);
    }
    public static void shtypHeresin(int num1,int num2){
        try{
            System.out.println("Heresi ne mes te numrave: "+(num1/num2));
        }catch(ArithmeticException e){
            System.out.println("Nuk mund te pjestoheni me zero(0).Ekzekutimi vazhdon ... ");
        }
    }
}
