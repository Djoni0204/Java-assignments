import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Set the values for the first coordinates
        System.out.println("Enter 2 number for 1st coordinates");
        Coordinate coordinate1 = new Coordinate();
        coordinate1.setValues(scanner);

        // Set the values for the 2nd coordinates
        System.out.println("Enter 2 number for 2nd coordinates");
        Coordinate coordinate2 = new Coordinate();
        coordinate2.setValues(scanner);

        scanner.close();

        Comparer comparer = new Comparer();
        if (comparer.compare(coordinate1, coordinate2)) {
            System.out.print("the coordinates are perpendicular to an axis");
        }
        else {
            System.out.print("the coordinates are not perpendicular to an axis");
        }
    }
}