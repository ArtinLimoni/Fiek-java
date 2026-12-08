package java_01;

import java.io.IOException;

public class Main {
    public static void main (String[] args) throws IOException {
        System.out.println("Hello world!");
        int numri;
        numri=10;
        float vlera1=5.0f;
        double vlera2=5.0;
        char c='c';
        String emri="Arlind Llukari";
        boolean isArlindGay=true;

        System.out.println("Emri: "+emri);

        int[] vargu=new int[5];
        vargu[0]=10;
        vargu[1]=8;
        vargu[2]=7;
        vargu[3]=8;
        vargu[4]=9;

        int [][] matrix= new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                matrix[i][j]=i+j;
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
            System.in.read();
        }
        for(int numer:vargu){

        }

    }
}
