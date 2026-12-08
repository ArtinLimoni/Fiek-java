package ligjerate;

interface Pagesa{
    void paguaj(int shuma);
}



class PagesaUPI implements Pagesa{
    @Override
    public void paguaj(int shuma){
        System.out.println("U paguan  "+shuma+" euro permes UPI-se");
    }

}

class PagesaMeKartele implements Pagesa {
    @Override
    public void paguaj(int shuma){
        System.out.println("U paguan "+shuma+" euro permes karteles");
    }
}



public class kryesore {
    public static void main(String[] args){
        Pagesa pagesaPare= new PagesaUPI();
        pagesaPare.paguaj(500);

        Pagesa pagesaDyte=new PagesaMeKartele();
        pagesaDyte.paguaj(1000);
    }

}
