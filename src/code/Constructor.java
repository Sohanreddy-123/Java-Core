class ConstructorType {

    private int age;
    private String str;

    /*ConstructorType(String str, int age) {
        this.age = age;
        this.str = str;
    } */
    void SetName(String str){
        this.str = str;
    }

    String GetName(){
       return str;
    }
    void Setage(int age){
        this.age = age;
    }
    int Getage(){.
       return age;
    }
}

public class Constructor {

    public static void main(String args[]) {

        ConstructorType cstr = new ConstructorType("Sohan",23);
            //cstr.SetName("Sohan");
            //cstr.Setage(23);
          System.out.println(cstr.GetName());
          System.out.println(cstr.Getage());
    }
}