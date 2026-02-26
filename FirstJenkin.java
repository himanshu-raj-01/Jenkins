package hr;

import java.util.*;

public class FirstJenkin {

    public static void main(String[] args) {

        Random random = new Random();
        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            numbers.add(random.nextInt(100) + 1);
        }

        System.out.println("Generated Numbers: " + numbers);

        // Sort the numbers
        Collections.sort(numbers);
        System.out.println("Sorted Numbers: " + numbers);

        // Calculate average
        double sum = 0;
        for (int num : numbers) {
            sum += num;
        }

        double average = sum / numbers.size();

        System.out.println("Highest Number: " + numbers.get(numbers.size() - 1));
        System.out.println("Lowest Number: " + numbers.get(0));
        System.out.println("Average: " + average);
    }
}
