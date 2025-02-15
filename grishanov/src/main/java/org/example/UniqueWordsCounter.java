import java.util.*;

public class UniqueWordsCounter {
    public static void main(String[] args) {
        String[] wordsArray = {
                "apple", "banana", "orange", "apple", "banana",
                "grape", "kiwi", "orange", "apple", "grape",
                "berry", "banana", "kiwi", "kiwi", "watermelon",
                "orange", "grape", "grapefruit", "banana"
        };

        countUniqueWords(wordsArray);
    }

    public static void countUniqueWords(String[] words) {
        Map<String, Integer> wordCount = new HashMap<>();

        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("Список уникальных слов и количество их вхождений:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}  