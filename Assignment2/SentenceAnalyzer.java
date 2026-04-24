public class SentenceAnalyzer {
    private final String[] paragraphs;
    private int[] sentencesPerParagraph;

    public SentenceAnalyzer(String[] paragraphs) {
        this.paragraphs = paragraphs;
    }

    public String[] analyze() {
        StringBuilder allSentences = new StringBuilder();
        sentencesPerParagraph = new int[paragraphs.length];

        for (int i = 0; i < paragraphs.length; i++) {
            String[] sentences = paragraphs[i].split("(?<=[.!?])\\s*");
            sentencesPerParagraph[i] = sentences.length;
            for (String sentence : sentences) {
                allSentences.append(sentence.trim()).append("\n");
            }
        }
        return allSentences.toString().split("\n");
    }

    public int[] getSentencesPerParagraph() {
        return sentencesPerParagraph;
    }
}

