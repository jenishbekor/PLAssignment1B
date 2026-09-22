import java.util.Scanner;

public class Digital {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int hours = n / 60;
        int minutes = n % 60;
        System.out.println(hours + " hours " + minutes + " minutes.");


    }

}
