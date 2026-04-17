import java.util.Scanner;

public class Coordinate {
    public int x;
    public int y;

    public void setValues(Scanner scanner) {
        System.out.print("Enter x: ");
        this.x = scanner.nextInt();

        System.out.print("Enter y: ");
        this.y = scanner.nextInt();
    }
}
