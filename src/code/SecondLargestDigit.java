package code;

import java.util.*;								
public class SecondLargestDigit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		int Largest=0;
		int sl=0;
				int sum = 0;
			while(a>0) {
				int rem=a%10;
				if(rem>Largest) {
					sl=Largest;
					Largest=rem;
			}else if(sl<rem && rem<Largest) {
				sl=rem;5
			}
				a=a/10;
		}
			
			System.out.println(sl);
			

	}

}

