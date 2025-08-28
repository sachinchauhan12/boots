import java.util.Scanner;

class Loop {
    public static void main(String args[]) {
        // For llop
        // for (int counter = 0; counter < 100; counter = counter + 1) {
        // System.out.println("Hello Input");

        // }

        // for (int counter = 0; counter < 10; counter++) {
        // System.out.print(counter+" ");

        // }

        // while
        // int i = 0;
        // while (i < 11) {
        // System.out.println(i);
        // i++;

        // }

        // do while
        // int j = 0;
        // int j = 20;
        // do {
        // System.out.println(j);
        // j++;
        // } while (j < 20);

        // Print the sum of fist n natural Numbers

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println(sum);
    }
}