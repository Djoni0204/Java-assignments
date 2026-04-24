public class ParagraphAnalyzer {
    private final String text;

    public ParagraphAnalyzer(String text) {
        this.text = text;
    }

    public String[] analyze() {
        return text.split("(\\r?\\n){2,}");
    }
}
