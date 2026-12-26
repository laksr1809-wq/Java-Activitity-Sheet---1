public class Ex10 {
    public static void main(String[] args) {
        int n = 121;
        int temporary = n;
        int reverse = 0;

        while (temporary > 0) {
            reverse = reverse * 10 + temporary % 10;
            temporary = temporary / 10;
        }

        if (reverse == n) {
            System.out.println(n + " is a palindrome");
        } else {
            System.out.println(n + " is not a palindrome");
        }
    }
}