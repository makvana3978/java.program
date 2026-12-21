import java.util.Scanner;
import java.util.Arrays;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[10];

        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < 10; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        System.out.println("Max1 = " + a[9]);
        System.out.println("Max2 = " + a[8]);
        System.out.println("Max3 = " + a[7]);
    }
}