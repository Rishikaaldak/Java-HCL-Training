interface CheckNumber {
    void check(int n);
}

public class Main {
    public static void main(String[] args) {

        CheckNumber obj = (n) -> {
            if (n % 2 == 0) {
                System.out.println("Even");
            } else {
                System.out.println("Odd");
            }
        };

        obj.check(10);
    }
}