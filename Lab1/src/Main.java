import Lab1.Graphics;
import Lab1.Statistics;

public class Main {

    public static void main(String[] args) {

        Statistics statistics = new Statistics();

        double[] numbers = statistics.generateRandomNumbers(100);

        System.out.println("Mean: " + statistics.mean(numbers));
        System.out.println("Variance: " + statistics.variance(numbers));
        System.out.println("Median: " + statistics.median(numbers));

        int[] frequency = statistics.freq(numbers);

        System.out.println("\nFrequency:");

        Graphics graphics = new Graphics();
        graphics.draw(frequency);
    }
}