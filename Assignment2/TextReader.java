import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TextReader {
    public String readFile() {
        Scanner console = new Scanner(System.in);
        System.out.print("Enter file path: ");
        String path = console.nextLine();
        console.close();

        StringBuilder text = new StringBuilder();
        try {
            Scanner fileReader = new Scanner(new File(path));
            while (fileReader.hasNextLine()) {
                text.append(fileReader.nextLine()).append("\n");
            }
            fileReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
        return text.toString().trim();
    }
}
