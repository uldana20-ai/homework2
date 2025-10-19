package kiss;

import java.util.Arrays;

public class PositivePrinter {
    public void printPositiveNumbers(int[] numbers) {
        for (int n : numbers) {
            if (n > 0) {
                System.out.println(n);
            }
        }
    }
}
