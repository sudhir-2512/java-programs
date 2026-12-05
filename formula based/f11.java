import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        double c = 2 * Math.PI * r;
        System.out.println("Circumference of Circle = " + c);
    }
}