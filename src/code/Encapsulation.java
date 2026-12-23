//This code is about Encapsulation
class Addition {

    private int a;

    void setData(int b) {
        a = b;
    }

    int getData() {
        return a;
    }
}

public class Encapsulation {

    public static void main(String[] args) {

        Addition ad = new Addition();

        ad.setData(12);

        System.out.println(ad.getData());
    }
}
