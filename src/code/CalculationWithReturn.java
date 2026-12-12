package code;
import java.util.*;
class Calculate {
    int n1, n2, res;

    int multiply() {
        n1 = 5;
        n2 = 5;
        res = n1 * n2;
        return res;

       // System.out.println(res);
    }
}

public class CalculationWithReturn {

    public static void main(String[] args) {

        Calculate c = new Calculate();
        int result = c.multiply();
        System.out.println(result);

    }
}
