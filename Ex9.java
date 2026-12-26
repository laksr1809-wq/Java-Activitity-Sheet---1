public class Ex9 {
    public static void main(String[] args) {
        int n = 1234;
        int temporary = n;
        int reverse = 0;

        while (temporary > 0) {
            int digit = temporary % 10;      // take the last digit
            reverse = reverse * 10 + digit;  // add it to the reversed number
            temporary = temporary / 10;      // remove the last digit
        }

        System.out.println("Reversed number = " + reverse);
    }
}