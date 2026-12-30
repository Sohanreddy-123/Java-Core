//This code is about type casting
package code;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte a = 42;
		float b = a;
		System.out.println(b);// converting one data type to another is know as typecasting
		//And these above part is known as implicit type casting
		
        int c = 51; //This is Explicit Typecasting.
        
        byte d=(byte)c;
        System.out.println(d);
	}

}
