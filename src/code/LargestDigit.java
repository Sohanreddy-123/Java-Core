//This code is About to find the larger diit from the given DIGITS
package code;

import java.util.*;								
public class LargestDigit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
				int sum = 0;
			while(a>0) {
				int rem=a%10;
				if(rem>sum) {
					sum=rem;
			}
				a=a/10;
		}
			
			System.out.println(sum);	
		
	}

}