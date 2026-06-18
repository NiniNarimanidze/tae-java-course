package homework9;

import java.util.HashMap;

/** @author Nino Narimanidze */
public class PhoneBook {

    static HashMap<String, String> phones = new HashMap<>();

    public static String findPhone(String name) {
        if (phones.containsKey(name)) {
            return phones.get(name);
        }
        return "არ მოიძებნა";
    }

    public static void main(String[] args) {
        phones.put("Nino", "598-22-79-76");
        phones.put("Eka", "555-22-33-44");
        phones.put("Beka", "555-11-22-33");
        phones.put("Lika", "555-99-88-77");

        System.out.println("Nino: " + findPhone("Nino"));
        System.out.println("Giorgi: " + findPhone("Giorgi"));

        for (String name : phones.keySet()) {
            System.out.println(name + " → " + phones.get(name));
        }
    }
}
