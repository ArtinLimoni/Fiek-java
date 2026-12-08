package java_01;

public class detyre1 {
    public static void main(String[] args){
        Banka Bank1=new Banka(12125,"Rb");
        LlogariaBankare Bankare1= new LlogariaBankare("1223","B1",Bank1,12,"euro");
        Bankare1.shtypDetajet();
        Bankare1.deponoShumen(10);
        Bankare1.terheqShumen(11);
        System.out.println();
        LlogariaBankare Bankare2= new LlogariaBankare("1212","B2",Bank1,14,"dollar");
        Bankare2.shtypDetajet();
        Bankare2.deponoShumen(20);
        Bankare2.terheqShumen(110);
        System.out.println();
        LlogariaBankare Bankare3= new LlogariaBankare("1212233","B3",Bank1,200,"euro");
        Bankare2.shtypDetajet();
        Bankare2.deponoShumen(-10);
        Bankare2.terheqShumen(11);

    }
}
class Banka{
    int id;
    String emri;
    Banka(int id,String emri){
        this.id=id;
        this.emri=emri;
    }
}
class LlogariaBankare{
    String id;
    String emri;
    Banka banka;
    int shuma;
    String valuta;
    LlogariaBankare(String id, String emri, Banka banka, int shuma, String valuta){
        this.id=id;
        this.emri=emri;
        this.banka=banka;
        this.shuma=shuma;
        this.valuta=valuta;
    }
    void shtypDetajet(){
        System.out.println("Id: "+id);
        System.out.println("Emri: "+emri);
        System.out.println("Banka id: "+banka.id+ " ,emri ibankes:"+banka.emri);
        System.out.println("Shuma: "+shuma);
        System.out.println("Valuta: "+valuta);
    }
    void deponoShumen(int shuma){
        if(shuma>0){
            this.shuma+=shuma;
        }else {
            System.out.println("Shuma nuk eshte valide");
        }

    }
    void terheqShumen(int shuma){
        if(shuma<this.shuma && shuma>-1){
            this.shuma-=shuma;
        }
        else{
            System.out.println("Shuma nuk eshte valide");
        }
    }

}