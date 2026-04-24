public class TextAnalyzer {
    private final String text;

    public TextAnalyzer(String text) {
        this.text = text;
    }

    public void analyze() {
        ParagraphAnalyzer paragraphAnalyzer = new ParagraphAnalyzer(text);
        String[] paragraphs = paragraphAnalyzer.analyze();

        SentenceAnalyzer sentenceAnalyzer = new SentenceAnalyzer(paragraphs);
        String[] sentences = sentenceAnalyzer.analyze();

        WordAnalyzer wordAnalyzer = new WordAnalyzer(sentences);
        String[] words = wordAnalyzer.analyze();

        System.out.printf("Number of paragraphs: %d\n", paragraphs.length);
        System.out.printf("Number of sentences: %d\n", sentences.length);
        System.out.printf("Number of words: %d\n", words.length);
        System.out.printf("Average word length: %.2f\n", wordAnalyzer.getAverageWordLength());
        System.out.printf("Lix score: %.2f\n", wordAnalyzer.calculateLix(words.length, sentences.length));

        System.out.println("\nSentences per paragraph:");
        int[] sentPerPara = sentenceAnalyzer.getSentencesPerParagraph();
        for (int i = 0; i < sentPerPara.length; i++) {
            System.out.printf("Paragraph %d: %d sentences\n", i + 1, sentPerPara[i]);
        }

        System.out.println("\nWords per sentence:");
        int[] wordsPerSentence = wordAnalyzer.getWordsPerSentence();
        for (int i = 0; i < wordsPerSentence.length; i++) {
            System.out.printf("Sentence %d: %d words\n", i + 1, wordsPerSentence[i]);
        }
    }
}
