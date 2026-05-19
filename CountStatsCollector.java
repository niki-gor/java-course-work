class CountStatsCollector {
    static int countWords(String text) {
        int wordCount = 0;

        for (int i = 0; i < text.length(); i++) {
            if (!Character.isAlphabetic(text.charAt(i))) {
                continue;
            }

            wordCount++;
            do {
                i++;
            } while (i < text.length() && Character.isAlphabetic(text.charAt(i)));
        }

        return wordCount;
    }

    static int countSentences(String text) {
        int sentenceCount = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i)  != '.' && text.charAt(i) != '?' && text.charAt(i) != '!') {
                continue;
            }

            sentenceCount++;
            do {
                i++;
            } while (i < text.length() && (text.charAt(i) == '.' || text.charAt(i) == '?' || text.charAt(i) == '!'));
        }

        return sentenceCount;
    }

    public static void printStats(String text) {
        System.out.printf("Количество слов: %s\n", countWords(text));
        System.out.printf("Количество предложений: %s\n", countSentences(text));
        System.out.printf("Количество символов: %s\n", text.length());
    }
}