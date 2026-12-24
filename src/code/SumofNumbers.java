//This code is about sum of given numbers
package code;

import java.util.Scanner;

public class SumofNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int sum=0;
		for(int i=0;i<=a;i++) {
			sum+=i;

	}
		System.out.println(sum);

}
}
