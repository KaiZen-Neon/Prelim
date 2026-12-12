
import java.util.Scanner;

public class occurrence{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] numbers = new int[3][4];
        int search, count = 0;

        System.out.println("Enter 12 numbers:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter a number to search: ");
        search = sc.nextInt();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if (numbers[i][j] == search) {
                    count++;
                }
            }
        }

        System.out.println("Occurrence/s: " + count);

        sc.close();
    }
}
