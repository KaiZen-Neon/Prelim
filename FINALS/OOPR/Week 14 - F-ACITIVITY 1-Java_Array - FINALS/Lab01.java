
import java.util.Scanner;

public class Lab01 {
    static Scanner sc = new Scanner(System.in);

    static int input(String msg, int min, int max) {
        int n;
        while (true) {
            System.out.print(msg);
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if (n >= min && n <= max)
                    return n;
            } else {
                sc.next();
            }
            System.out.println("Invalid input! Try again.");
        }
    }

    static void display(int[] scores) {
        int total = 0, highest = 0, lowest = 100;
        int pass = 0, fail = 0;

        for (int i = 0; i < scores.length; i++) {
            total += scores[i];

            if (scores[i] > highest)
                highest = scores[i];

            if (scores[i] < lowest)
                lowest = scores[i];

            if (scores[i] >= 75)
                pass++;
            else
                fail++;
        }

        System.out.printf("%nAverage: %.2f%n", (double) total / scores.length);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.println("Passing: " + pass);
        System.out.println("Failing: " + fail);

        System.out.print("Student(s) with highest score: ");
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == highest)
                System.out.print((i + 1) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int n = input("Number of students (1-50): ", 1, 50);
        int[] scores = new int[n];

        for (int i = 0; i < n; i++) {
            scores[i] = input("Enter score of student " + (i + 1) + ": ", 0, 100);
        }

        display(scores);
        sc.close();
    }
}
