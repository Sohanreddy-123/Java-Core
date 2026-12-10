package code;

public class SandGlassPattern {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=0;i<4;i++) {
            System.out.println(" ");
			for(int j=0;j<=5;j++) {
				if((i==2||i==3)&&(j==0||j==1||j==4||j==5))
				{
					System.out.print("  ");
				}else {
				System.out.print("* ");
				}
				
			}
			System.out.println();
			
		}
		

	}

}
