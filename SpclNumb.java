import java.util.*;

class SpclNumb{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = 0;
        int num = n;

        while (num > 0) {
            int digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }

        if (sum % 2 == 0) {
            System.out.println("It is a special number");
        } else {
            System.out.println("It is not a special number");
        }
    }
}