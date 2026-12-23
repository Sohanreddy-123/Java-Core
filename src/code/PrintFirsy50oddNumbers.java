//This code print's First 50 odd numbers
package code;

import java.util.Scanner;

public class PrintFirsy50oddNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		for(int i=0;i<=a;i++) {
		if(i%2!=0) {
			System.out.println(i);
		}

	}

}
}
