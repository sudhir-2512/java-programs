import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double f, c;
        System.out.print("Enter Fahrenheit: ");
        f = sc.nextDouble();
        c = (f - 32) * 5 / 9;
        System.out.println("Celsius = " + c);
    }
}