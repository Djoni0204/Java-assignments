public class Assignment2 {
    public static void main(String[] args) {
        TextReader reader = new TextReader();
        String text = reader.readFile();

        if (text != null && !text.isEmpty()) {
            TextAnalyzer analyzer = new TextAnalyzer(text);
            analyzer.analyze();
        } else {
            System.out.println("No text to analyze.");
        }
    }
}
