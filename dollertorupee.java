import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter US Dollar: ");
        double dollar = sc.nextDouble();

        System.out.print("Enter exchange rate: ");
        double rate = sc.nextDouble();

        double rupees = dollar * rate;

        System.out.println("Indian Rupees = " + rupees);
    }
}