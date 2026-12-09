
package code;

import java.util.Scanner;

public class ASCIIValueofaChar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String str = sc.next();

        int ascii = 0;

        for (int i = 0; i < str.length(); i++) {

            ascii = ascii + str.charAt(i);

        }

        System.out.println("Total ASCII value: " + ascii);

        sc.close();
    }
}
