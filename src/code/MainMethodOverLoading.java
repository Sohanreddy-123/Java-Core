public class MainMethodOverLoading {
    public static void main(String[] args){
        System.out.println("java main method");
        main("Sohan",2);
    }

    public static void main(int a,int args){
        System.out.println("Run int,args method only");
    }
    public static void main(String a,int args){
        System.out.println("Main method");
    }
}
// we can overide the main methos as well in Java But the main methos should be there (String[] args Mandatory).
