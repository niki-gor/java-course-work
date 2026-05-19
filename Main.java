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

        StatsCollector[] statCollectors = {
            new CountStatsCollector(input),
            new LetterStatsCollector(input),
        };

        for (StatsCollector statCollector : statCollectors) {
            statCollector.printStats();
        }
    }
}
