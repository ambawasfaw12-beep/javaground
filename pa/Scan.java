package pa;
import java.util.Scanner;

public class Scan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number");
        double first = scanner.nextDouble();

        System.out.println("Enter the second number");
        double second = scanner.nextDouble();

        System.out.println("Sum:" + (first + second));
        System.out.println("Difference:" + (first - second));
        System.out.println("Multiplication:" + (first * second));
        System.out.println("Divsion:" + (first / second));

        // System.out.print("Enter you name");
        // String name = scanner.nextLine();

        // System.out.print("Enter you age");
        // int age = scanner.nextInt();

        // System.out.print("Enter you cgpa");
        // double cgpa = scanner.nextDouble();

        // System.out.println("Name:" + name);
        // System.out.println("Age:" + age);
        // System.out.println("cgpa" + cgpa);
        scanner.close();
    }
}
