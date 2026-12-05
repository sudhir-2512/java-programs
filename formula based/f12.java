import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side: ");
        double s = sc.nextDouble();
        double area = 6 * s * s;
        double volume = s * s * s;
        double perimeter = 12 * s;
        System.out.println("Surface Area = " + area);
        System.out.println("Volume = " + volume);
        System.out.println("Perimeter = " + perimeter);
    }
}