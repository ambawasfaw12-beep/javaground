package pa;
import java.util.Scanner;;

public class Grade {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter you name: ");
        String name = scanner.nextLine();
        System.out.println("Enter makr 1: ");
        double mark1 = scanner.nextDouble();
        System.out.println("Enter makr 2: ");
        double mark2 = scanner.nextDouble();
        System.out.println("Enter makr 3: ");
        double mark3 = scanner.nextDouble();

        double total = mark1 + mark2 + mark3;
        double average = total / 3;
        int intAverage = (int) average;

        System.out.println("Name:" + name);
        System.out.println("total" + total);
        System.out.println("average:" + average);
        System.out.println("integer average" + intAverage);

        scanner.close();
    }
}
