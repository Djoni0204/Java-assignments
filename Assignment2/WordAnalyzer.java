public class WordAnalyzer {
    private final String[] sentences;
    private int[] wordsPerSentence;

    public WordAnalyzer(String[] sentences) {
        this.sentences = sentences;
    }

    public String[] analyze() {
        StringBuilder allWords = new StringBuilder();
        wordsPerSentence = new int[sentences.length];

        for (int i = 0; i < sentences.length; i++) {
            String[] words = sentences[i].split("\\W+");
            wordsPerSentence[i] = words.length;
            for (String word : words) {
                if (!word.isEmpty()) {
                    allWords.append(word).append("\n");
                }
            }
        }
        return allWords.toString().split("\n");
    }

    public int[] getWordsPerSentence() {
        return wordsPerSentence;
    }

    public double getAverageWordLength() {
        String[] words = analyze();
        int totalLength = 0;
        for (String word : words) {
            totalLength += word.length();
        }
        return words.length == 0 ? 0 : (double) totalLength / words.length;
    }

    public double calculateLix(int numWords, int numSentences) {
        String[] words = analyze();
        int longWords = 0;
        for (String word : words) {
            if (word.length() > 6) longWords++;
        }
        return numSentences == 0 ? 0 : (double) numWords / numSentences + 100.0 * longWords / numWords;
    }
}
