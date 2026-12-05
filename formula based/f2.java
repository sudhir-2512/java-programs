import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side: ");
        double s = sc.nextDouble();

        double area = s * s;

        System.out.println("Area of Square = " + area);

        sc.close();
    }
}