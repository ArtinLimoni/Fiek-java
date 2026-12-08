
package java_07;

import java.util.HashMap;
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        // HashSet
        HashSet<String> studentIdSet = new HashSet<>();

        studentIdSet.add("2025-05-110");
        studentIdSet.add("2025-05-111");
        studentIdSet.add("2025-05-112");

        boolean containsId = studentIdSet.contains("2025-05-112");

        studentIdSet.remove("2025-05-110");

        studentIdSet.add("2025-05-111");

        System.out.println("Student ids: " + studentIdSet);

        // For-each
        for (String e : studentIdSet) {
            System.out.println("Elementi: " + e);
        }

        // forEach me Lambda
        studentIdSet.forEach(
                (e) -> {
            System.out.println("Element: " + e);
        });

        // HashMap
        HashMap<String, Studenti> studentIdMap = new HashMap<>();

        studentIdMap.put("2025-05-110",new Studenti("Filan", 20));

        Studenti std = new Studenti("Fisteku", 21);

        studentIdMap.put("2025-05-111", std);

        studentIdMap.forEach(
                (k,v)->{
                    //code to execute
                }
        );
    }

    // Klasa Studenti
    static class Studenti {
        String name;
        int age;

        public Studenti(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }
}
