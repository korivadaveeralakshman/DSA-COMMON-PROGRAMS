
import java.util.Scanner;

public class PowerofThree{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        int power = 1;

        while (power < n) {
            power = power * 3;
        }

        if (power == n) {
            System.out.println("Power of 3");
        } else {
            System.out.println("Not a power of 3");
        }
    }
}
