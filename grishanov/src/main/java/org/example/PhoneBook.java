import java.util.*;

public class PhoneBook {
    private Map<String, List<String>> phoneBook;

    public PhoneBook() {
        phoneBook = new HashMap<>();
    }

    public void add(String lastName, String phoneNumber) {
        phoneBook.putIfAbsent(lastName, new ArrayList<>());
        phoneBook.get(lastName).add(phoneNumber);
    }

    public List<String> get(String lastName) {
        return phoneBook.getOrDefault(lastName, new ArrayList<>());
    }

    public static void main(String[] args) {
        PhoneBook pb = new PhoneBook();
        pb.add("Smith", "123-4567");
        pb.add("Johnson", "234-5678");
        pb.add("Smith", "987-6543");
        pb.add("Williams", "345-6789");
        pb.add("Johnson", "876-5432");

        System.out.println("Телефонные номера для Sasha: " + pb.get("Smith"));
        System.out.println("Телефонные номера для masha: " + pb.get("Johnson"));
        System.out.println("Телефонные номера для dasha: " + pb.get("Williams"));
        System.out.println("Телефонные номера для pit: " + pb.get("Brown")); // несуществующая фамилия
    }
} 