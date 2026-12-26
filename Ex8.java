public class Ex8 {
    public static void main(String[] args) {
        int n = 123;
        int temporary = n;
        int sum = 0;

        while (temporary > 0) {
            sum = sum + temporary % 10;
            temporary = temporary / 10;
        }

        if (sum % 2 == 0) {
            System.out.println(n + " is a special number");
        } else {
            System.out.println(n + " is not a special number");
        }
    }
}