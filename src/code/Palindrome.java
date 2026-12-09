package code;
import java.util.*;
public class Palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=a;
		int digit;
		int Result=0;
		while(a>0) {
			digit = a%10;
			Result = Result*10 + digit;
			a = a/10;
		}
		if(Result == b) {
		System.out.println("Palindrome Number");
		}
	else {
		System.out.println("Not A Palindrome Number");
		}
	}
}
