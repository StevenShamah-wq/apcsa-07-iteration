import java.util.Scanner;

public class StatsCollector {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // declare count, sum, min, max
        int count = 0;
        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int highScores = 0;

        System.out.println("What is the score? ");
        int score = in.nextInt();

        while (score != -1) {
            count++;
            sum += score;
            if (score > max) max = score;
            if (score < min) min  = score;
            if (score >= 90) {
                highScores++;
            }
            score = in.nextInt();
        }
        System.out.println("Count: " + count);
        System.out.println("Sum: " + sum); 
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
        System.out.println("Average: " + (double) sum/count);
        System.out.println("High Score Count: " + highScores);
        System.out.println("Percentage: " + (double) highScores/count * 100.0);
    }
}
