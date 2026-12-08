package ligjerate;

import org.w3c.dom.ls.LSOutput;

interface MjetiTransportues{
    void marsha(String m);
    void rritja(int shpejtesia);
    void zvogelimi(int zvogelimi);
}

class Bicikleta implements MjetiTransportues{
    @Override
    public void marsha(String m){
        System.out.println("Marsha: "+m);
    };
    public void rritja(int shpejtesia){
        System.out.println("Shpejtsia :"+shpejtesia);
    }
    public void zvogelimi(int zvogelimi){
        System.out.println("Zvogelimi: "+zvogelimi);
    }
}

class Motocikleta implements MjetiTransportues{
    @Override
    public void marsha(String m){
        System.out.println("Marsha: "+m);
    };
    public void rritja(int shpejtesia){
        System.out.println("Shpejtsia :"+shpejtesia);
    }
    public void zvogelimi(int zvogelimi){
        System.out.println("Zvogelimi: "+zvogelimi);
    }
}

public class MjetiaTransportues {
    public static void main(String []args){
        MjetiTransportues mjeti1= new Bicikleta();
        mjeti1.marsha("automatik");
        mjeti1.rritja(150);
        mjeti1.zvogelimi(35);

        MjetiTransportues mjeti2= new Motocikleta();
        mjeti2.marsha("automatik");
        mjeti2.rritja(150);
        mjeti2.zvogelimi(35);

    }
}
