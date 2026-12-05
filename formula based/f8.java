import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side: ");
        double s = sc.nextDouble();
        double p = 4 * s;
        System.out.println("Perimeter of Square = " + p);
    }
}