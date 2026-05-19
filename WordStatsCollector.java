import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;

class WordStatsCollector {
    static boolean isPalindrome(String word) {
        final int halfLength = word.length() / 2;

        for (int i = 0; i < halfLength; i++) {
            if (word.charAt(i) != word.charAt(word.length() - 1 - i)) {
                return false;
            }
        }

        return true;
    }

    public static void printStats(String text) {
        HashMap<String, Integer> wordCount = new HashMap<>();

        String minLengthWord = null;
        String maxLengthWord = null;

        ArrayList<String> palindromes = new ArrayList<>();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            if (!Character.isAlphabetic(text.charAt(i))) {
                continue;
            }

            do {
                sb.append(text.charAt(i));
                i++;
            } while (i < text.length() && Character.isAlphabetic(text.charAt(i)));
            String word = sb.toString();

            sb.setLength(0);

            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);

            if (minLengthWord == null || word.length() < minLengthWord.length()) {
                minLengthWord = word;
            }

            if (maxLengthWord == null || word.length() > maxLengthWord.length()) {
                maxLengthWord = word;
            }

            if (isPalindrome(word)) {
                palindromes.add(word);
            }
        }

        if (wordCount.isEmpty()) {
            return;
        }

        System.out.println("Топ популярных слов:");
        for (int i = 0; !wordCount.isEmpty() && i < 5; i++) {
            int maxCount = 0;
            String maxCountWord = "";
            for (Entry<String, Integer> entry : wordCount.entrySet()) {
                String word = entry.getKey();
                int count = entry.getValue();
                if (count > maxCount) {
                    maxCount = count;
                    maxCountWord = word;
                }
            }

            wordCount.remove(maxCountWord);

            System.out.printf("%s: %d\n", maxCountWord, maxCount);
        }

        System.out.printf("Самое короткое слово: %s\n", minLengthWord);
        System.out.printf("Самое длинное слово: %s\n", maxLengthWord);

        System.out.println("Палиндромы:");
        for (String palindrome : palindromes) {
            System.out.println(palindrome);
        }
    }
}
