import java.util.StringTokenizer;

class CountStatsCollector {
    static int countWords(String text) {
        int wordCount = 0;

        StringTokenizer tokenizer = new StringTokenizer(text, " ");

        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            for (int i = 0; i < token.length(); i++) {
                if (Character.isAlphabetic(token.charAt(i))) {
                    wordCount++;
                    break;
                }
            }
        }

        return wordCount;
    }

    static int countSentences(String text) {
        int sentenceCount = 0;

        StringTokenizer tokenizer = new StringTokenizer(text, ".?!");

        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            for (int i = 0; i < token.length(); i++) {
                if (Character.isAlphabetic(token.charAt(i))) {
                    sentenceCount++;
                    break;
                }
            }
        }

        return sentenceCount;
    }

    public static void printStats(String text) {
        System.out.printf("Количество слов: %s\n", countWords(text));
        System.out.printf("Количество предложений: %s\n", countSentences(text));
        System.out.printf("Количество символов: %s\n", text.length());
    }
}