//  Method OverLoading.

class Addition{
    int  add(int a,int b){
        int c = a+b;
        return c;
    }
    int add(int a,int b,int d){
        int c = a+b+d;
        return c;
    }
    int add(int a,float b){
        int c = (int)(a+b);
        return c;
    }
}
public class MethodOverloading {
    public static void main(String[] args){
    int Result;
    Addition ad = new Addition();
    Result = ad.add(10,21);
    System.out.println(Result);
    
}
}
