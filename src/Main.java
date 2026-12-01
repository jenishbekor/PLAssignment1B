import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList();

        numbers.add(45);
        numbers.add(32);
        numbers.add(25);

        numbers.add(0, 12);

        // numbers = [12, 45, 32, 25]
        Integer a = 45;
        numbers.remove( a );
        System.out.println( numbers.indexOf(32) );

        System.out.println( numbers );

        Collections.sort(numbers);
        System.out.println(numbers);

        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println(numbers);

        System.out.println( Collections.max(numbers));
        System.out.println( Collections.min(numbers));



        ArrayList<String> list = new ArrayList<>();
        list.add("Islam");
        list.add("Nuran");
        list.add("Aiturgan");
        list.add("Erbol");
        list.add("Asema");

        System.out.println(list);

        Collections.sort(list);

        System.out.println(list);



    }

}