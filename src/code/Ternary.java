//This code is about Ternary Operator.
package code;
import java.util.Scanner;
public class Ternary {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
	//#Syntax	// ternary --->>> (condition)? if value true : if value false ;
		
		String result = (a>18)? "accepted to vote":"Not accepted to vote";
		System.out.println(result);

	}

}
