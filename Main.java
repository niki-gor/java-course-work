import java.io.IOException;

public class Main {
    public static void main() {
        String input = null;

        try {
            byte[] allBytes = System.in.readAllBytes();
            input = new String(allBytes);
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }

        CountStatsCollector.printStats(input);
        LetterStatsCollector.printStats(input);
        WordStatsCollector.printStats(input);
    }
}
