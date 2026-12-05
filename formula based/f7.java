import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double c, f;
        System.out.print("Enter Celsius: ");
        c = sc.nextDouble();
        f = (c * 9 / 5) + 32;
        System.out.println("Fahrenheit = " + f);
    }
}