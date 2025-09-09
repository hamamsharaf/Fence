import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] heights = new int[n];

        for (int i = 0; i < n; i++) {
            heights[i] = sc.nextInt();
        }
        int currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += heights[i];
        }

        int minSum = currentSum;
        int minIndex = 0;
        for (int i = k; i < n; i++) {
            currentSum += heights[i] - heights[i - k];
            if (currentSum < minSum) {
                minSum = currentSum;
                minIndex = i - k + 1;
            }
        }

        System.out.println(minIndex + 1);
    }
}