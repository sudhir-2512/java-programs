import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        if (marks >= 35) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
    }
}