package ligjerate;
interface Mbledhja{
    int mbledh(int numriPare,int numriDyte);
}
interface Zbritja{
    int zbret(int numriPare,int numriDyte);
}
class Llogaritesi implements Mbledhja, Zbritja{
    @Override
    public int mbledh(int numriPare, int numriDyte){
        return numriPare+numriDyte;
    }
    public int zbret(int numriPare, int numriDyte){
        return numriPare-numriDyte;
    }

}

public class main {
    public static void main (String []args){

    }
}
