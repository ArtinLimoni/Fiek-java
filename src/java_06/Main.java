package java_06;

import java.util.Locale;

public class Main {
    public static void main(String[] args){
        //String pool = [ ]

        String name="Filan Fisteku";//["Filan Fisteku"]

        name="Fisteku Filan"; //["Filan Fisteku", "Fisteku Filan"]

        String name3="Filan Fisteku";//["Filan Fisteku", "Fisteku Filan"]

        name=name.toUpperCase();
        name=name.toLowerCase();
        name=name.trim();
        name=name.replace("fi","li");
        name=name+ "Fisteku";
        name.concat("Fisteku");
        name.substring(0,5);
        char c=name.charAt(3);
        char [] chars =name.toCharArray();//"Filan"=>['F','i','l','a','n']
        name=new String(chars);
        //Sot eshte nje dite e mire

        name.split("");//["Sot","eshte","nje","dite","e","mire"]
        boolean isEmpty=name.isEmpty();
        name.indexOf("eshte");


        System.out.println(name);

        String name2= new String("Filan Fisteku");

        String text1="Hello World!";
        String text2="Hello World!";

        System.out.println("text1==text2 : "+(text1==text2));
        boolean sameContent=text1.equals(text2);
        boolean contains=text1.contains(text2);

    }
}
