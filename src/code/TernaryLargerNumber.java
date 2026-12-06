package code;
import java.util.Scanner;

public class TernaryLargerNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		
		String max = (a > b) 
			    ? ((a > c) ? "A is greater" : "C is greater")
			    : ((b > c) ? "B is greater" : "C is greater");

			System.out.println(max);
}
}
