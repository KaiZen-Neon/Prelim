import java.util.Scanner;

public class highest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[5];
        int high;

        System.out.print("Enter five numbers: ");

        for(int i = 0; i < 5; i++) {
            num[i] = sc.nextInt();
        }

        high = num[0];

        for(int i = 0; i < 5; i++){
            if (num[i] > high) {
                high = num[i];
            }
        }

        System.out.println("The highest is : " + high);
        System.out.println("The difference from the highest are: ");

        for(int i = 0; i < 5; i++){
            System.out.println(high + " - " + num[i] + " = " + (high - num[i]));
        }

        sc.close();
    }
}
