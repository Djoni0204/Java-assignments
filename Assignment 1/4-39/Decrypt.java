public class Decrypt {
    public static String decryptNumber(int number) {
        // subtracts 7 and adds 10 and gets the last digit, to reverse the code.
        String decodedCode = "";
        for (char i : String.valueOf(number).toCharArray()) {
            int digit = i - '0';
            digit = (digit - 7 + 10) % 10;
            decodedCode += (char) (digit + '0');
        }

        // swap the 1st and 3rd digit.
        char[] decodedCodeArray = decodedCode.toCharArray();
        char firstDigit = decodedCodeArray[0];
        decodedCodeArray[0] = decodedCodeArray[2];
        decodedCodeArray[2] = firstDigit;

        return new String(decodedCodeArray);
    }
}