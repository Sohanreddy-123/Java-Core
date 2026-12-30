////This code prints about the A Star pattern
package code;

public class PatternA {

	public static void main(String[] args) {
		int n=4;
		for(int i=0;i<=n;i++) {
			for(int j=0;j<=n;j++) {
				if(i==0 || j==0 || j==4 || i==2) {
             if((i==0&&j==0)||(i==0&&j==4)) {
						
						System.out.print("  ");
					}
					else {
					System.out.print("* ");
				
					}
				}
				else {
					System.out.print("  ");
				}
			
			
		}
			System.out.println();
	}
	}}
