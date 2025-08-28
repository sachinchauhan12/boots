import java.util.Scanner;

class Funcation {
    public static int sumValue(int a, int b) {
        int sum = a + b;
        return sum;

    }

    public static int calculateProduct(int a, int b) {
        return a * b;

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = sumValue(a, b);
        System.out.println("Sum of two number is :" + sum);
        System.out.println("Product of two number is multi :" + calculateProduct(a, b));

    }

}