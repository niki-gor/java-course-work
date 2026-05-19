import java.util.StringTokenizer;

class CountStatsCollector extends StatsCollector {
    CountStatsCollector(String text) {
        super(text);
    }

    int countWords() {
        int wordCount = 0;

        StringTokenizer tokenizer = new StringTokenizer(this.getText(), " ");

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

    int countSentences() {
        int sentenceCount = 0;

        StringTokenizer tokenizer = new StringTokenizer(this.getText(), ".?!");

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

    @Override
    public void printStats() {
        System.out.printf("Количество слов: %s\n", this.countWords());
        System.out.printf("Количество предложений: %s\n", this.countSentences());
        System.out.printf("Количество символов: %s\n", this.getText().length());
    }
}