package Assignment3;

public class GridCell {
    private String content = "   "; // default content
    private Color backgroundColor = new Color(255, 255, 255);
    private Color foregroundColor = new Color(0, 0, 0);

    public void setContent(String content) {
        this.content = content;
    }

    public void setColor(Color bg, Color fg) {
        this.backgroundColor = bg;
        this.foregroundColor = fg;
    }

    public void printGridCell() {
        String ANSI_RESET = "\u001B[0m";
        System.out.print(Color.colorCode(backgroundColor, foregroundColor) + content + ANSI_RESET);
    }
    public Color getBackgroundColor() {
        return backgroundColor;
    }
}
