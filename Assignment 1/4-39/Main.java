import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("press E to encrypt a number or D to decrypt a number: ");
        String option = scanner.next().toUpperCase();

        int number = 0;
        while (number < 1000 || number > 9999) {
            System.out.print("Enter a 4 digit number: ");
            number = scanner.nextInt();
            if (number < 1000 || number > 9999) {
                System.out.println("Invalid input. Please enter a 4 digit number.");
            }
        }
        scanner.close();

        if (option.equals("E")) {
            Encrypt encryptor = new Encrypt();
            System.out.println(encryptor.encryptNumber(number));
        } else if (option.equals("D")) {
            Decrypt decryptor = new Decrypt();
            System.out.println(decryptor.decryptNumber(number));
        }
        else {
            System.out.println("Invalid option. Please enter E for encrypt or D for decrypt.");
        }
    }
}