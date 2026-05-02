package Assignment3;

public class Grid {
    private int h, w;
    private GridCell[][] cells;

    public Grid(int h, int w) {
        this.h = h;
        this.w = w;
        cells = new GridCell[h][w];
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                cells[y][x] = new GridCell();
            }
        }
    }

    public void drawRectangle(Rectangle rectangle) {
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Point p = new Point(x, y);
                if (rectangle.isInside(p)) {
                    Color existing = cells[y][x].getBackgroundColor();
                    Color mixed = Color.mixColors(existing, rectangle.getColor());
                    cells[y][x].setColor(mixed, new Color(0, 0, 0));
                    cells[y][x].setContent("   ");
                }
            }
        }
    }

    public void drawCircle(Circle circle) {
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Point p = new Point(x, y);
                if (circle.isInside(p)) {
                    Color existing = cells[y][x].getBackgroundColor();
                    Color mixed = Color.mixColors(existing, circle.getColor());
                    cells[y][x].setColor(mixed, new Color(0, 0, 0));
                    cells[y][x].setContent("   ");
                }
            }
        }
    }

    private void clearConsole() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                Runtime.getRuntime().exec("clear");
            }
        } catch (Exception ex) {
            System.out.println("Could not clear console.");
        }
    }

    public void renderGrid() {
        clearConsole();
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                cells[y][x].printGridCell();
            }
            System.out.println();
        }
    }
}
