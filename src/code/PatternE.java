//This code prints about the E Star pattern
package code;

public class PatternE {

	public static void main(String[] args) {
		int n=4                  ;
		for(int i=0;i<=n;i++) {
			for(int j=0;j<=n;j++) {
				if(i==0 || j==0 || i==n || i==2 ) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}

	}

}
