import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x1, y1, x2, y2, d;
        System.out.print("Enter x1: ");
        x1 = sc.nextDouble();
        System.out.print("Enter y1: ");
        y1 = sc.nextDouble();
        System.out.print("Enter x2: ");
        x2 = sc.nextDouble();
        System.out.print("Enter y2: ");
        y2 = sc.nextDouble();
        d = Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));
        System.out.println("Distance = " + d);
    }
}