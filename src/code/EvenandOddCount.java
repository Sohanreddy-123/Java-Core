//This code is about to find Even or Odd Number
package code;
import java.util.*;
public class EvenandOddCount {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int a=sc.nextInt();
		int even=0;
		int odd = 0;
		int rem;
		int sum=0;
		while(a>0) {
			
			rem=a%10;
			if(rem%2==0) {
				 even=even+1;
			}else {
				 odd=odd+1;
			}
			a=a/10;
		}
		
    System.out.println(even);
    System.out.println(odd);
	}

}
