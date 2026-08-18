package Lab1;

import java.util.Arrays;
import java.util.Random;

public class Statistics implements IStats {

    @Override
    public double[] generateRandomNumbers(int size) {
        double[] numbers = new double[size];
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            numbers[i] = random.nextDouble();
        }

        return numbers;
    }

    @Override
    public double mean(double[] numbers) {
        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }

    @Override
    public double variance(double[] numbers) {
        double mean = mean(numbers);
        double sum = 0;

        for (double number : numbers) {
            sum += Math.pow(number - mean, 2);
        }

        return sum / numbers.length;
    }

    @Override
    public double median(double[] numbers) {
        double[] sortedNumbers = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sortedNumbers);

        int middle = sortedNumbers.length / 2;

        if (sortedNumbers.length % 2 == 0) {
            return (sortedNumbers[middle - 1] + sortedNumbers[middle]) / 2;
        }

        return sortedNumbers[middle];
    }

    @Override
    public int[] freq(double[] numbers) {
        int[] frequency = new int[10];

        for (double number : numbers) {
            int index = (int) (number * 10);

            if (index == 10) {
                index = 9;
            }

            frequency[index]++;
        }

        return frequency;
    }
}