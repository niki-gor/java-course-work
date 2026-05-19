class LetterStatsCollector {
    static final char EnglishFirstUppercaseLetter = 'A';
    static final char EnglishLastUppercaseLetter = 'Z';

    static final char RussianFirstUppercaseLetter = 'А';
    static final char RussianLastUppercaseLetter = 'Я';

    public static void printStats(String text) {
        int[] englishLetters = new int[EnglishLastUppercaseLetter - EnglishFirstUppercaseLetter + 1];
        int[] russianLetters = new int[RussianLastUppercaseLetter - RussianFirstUppercaseLetter + 1];

        for (int i = 0; i < text.length(); i++) {
            char uppercased = Character.toUpperCase(text.charAt(i));
            if (EnglishFirstUppercaseLetter <= uppercased && uppercased <= EnglishLastUppercaseLetter) {
                englishLetters[uppercased - EnglishFirstUppercaseLetter]++;
            } else if (RussianFirstUppercaseLetter <= uppercased && uppercased <= RussianLastUppercaseLetter) {
                russianLetters[uppercased - RussianFirstUppercaseLetter]++;
            }
        }

        System.out.println("Количество латинских букв:");
        for (char i = EnglishFirstUppercaseLetter; i <= EnglishLastUppercaseLetter; i++) {
            System.out.printf("%c:%d  ", i, englishLetters[i - EnglishFirstUppercaseLetter]);
        }
        System.out.println();

        System.out.println("Количество русских букв:");
        for (char i = RussianFirstUppercaseLetter; i <= RussianLastUppercaseLetter; i++) {
            System.out.printf("%c:%d  ", i, russianLetters[i - RussianFirstUppercaseLetter]);
        }
        System.out.println();
    }
}