package kiss;

public class SafeDivider {
    public int divide(int a, int b) {
        if (b == 0) {
            System.out.println("Деление на ноль недопустимо!");
            return 0;
        }
        return a / b;
    }
}
