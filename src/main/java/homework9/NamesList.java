package homework9;

import java.util.ArrayList;

/** @author Nino Narimanidze */
public class NamesList {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Nino");
        names.add("Anna");
        names.add("Beka");
        names.add("Lika");
        names.add("Eka");

        System.out.println("Size: " + names.size());
        System.out.println("First: " + names.get(0) + ", Last: " + names.get(names.size() - 1));

        names.remove(2);
        System.out.println("Contains Nino? " + names.contains("Nino"));

        for (String name : names) {
            System.out.println(name);
        }
    }
}