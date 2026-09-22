import java.util.Scanner;

public class BalancedNumber {


    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int d = n % 10;
        int c = (n / 10) % 10;
        int b = (n / 100) % 10;
        int a = n / 1000;

        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(c + " + " + d + " = " + (c + d));

        if( a+b == c+d) {
            System.out.println("Balanced");
        }
        else {
            System.out.println("Not balanced.");
        }

    }

}
