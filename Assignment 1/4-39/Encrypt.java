public class Encrypt {
    public static String encryptNumber(int number) {
        // Add 7 to each digit and then modulus 10 to get the remainder
        String newCode = "";
        for (char i : String.valueOf(number).toCharArray()) {
            int digit = i - '0';
            digit = (digit + 7) % 10;
            newCode += (char) (digit + '0');
        }
        
        // Swap the 1st and 3rd digit
        char[] newCodeArray = newCode.toCharArray();
        char firstDigit = newCodeArray[0];
        newCodeArray[0] = newCodeArray[2];
        newCodeArray[2] = firstDigit;

        return new String(newCodeArray);
    }
}
