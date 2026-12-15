
import java.util.Scanner;

class MarksCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Subject 1 Mark: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Subject 2 Mark: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Subject 3 Mark: ");
        int m3 = sc.nextInt();

        System.out.print("Enter Subject 4 Mark: ");
        int m4 = sc.nextInt();

        System.out.print("Enter Subject 5 Mark: ");
        int m5 = sc.nextInt();

        int total = m1 + m2 + m3 + m4 + m5;

        double average = total / 5.0;
        double percentage = (total / 500.0) * 100;

        System.out.println("Total Marks = " + total);
        System.out.println("Average = " + average);
        System.out.println("Percentage = " + percentage + "%");

        sc.close();
    }
}
