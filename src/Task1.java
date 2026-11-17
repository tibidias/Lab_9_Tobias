import java.util.Scanner;
import java.lang.Math;

public class Task1 {
    static void main() {
        Scanner scan = new Scanner(System.in);
        int[] dataPoints = new int[100];
        int sum = 0;
        int userInput = InputHelper.getRangeInt(scan, "Enter a number between 1 and 100.", 1, 100);
        int userNum = 0;


        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = (int) (Math.random() * 99) + 1;
        }

        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i] + "|");
        }
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
            if (min > dataPoints[i]) {
                min = dataPoints[i];
            }

            if (max < dataPoints[i]) {
                max = dataPoints[i];
            }
        }

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userInput) {
                userNum += 1;

            }
        }
            System.out.println("\nSum: " + sum);
            System.out.println("Average:" + sum / dataPoints.length);
            System.out.println("Min:" + min);
            System.out.println("Max:" + max);
            System.out.println("Your number appears " + userNum + " times.");

    }
}
