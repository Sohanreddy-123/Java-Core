package code;

import java.util.*;
public class PrimeNumber {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a =sc.nextInt();
		int count=0;
		for(int i=2;i<=a;i++) {
			if(a%i==0) {
				count=count+1;
			}
		}
		if(count>2) {
			System.out.println("Not a Prime Number");
		}else {
			System.out.println("Prime Number");
		}
	}

}
