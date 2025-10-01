import java.util.*;
import java.util.stream.*;

public class FilterDivisibleByFive {
    public static void main(String[] args) {
        // Step 1: Create the ArrayList
        List<Integer> numbers = Arrays.asList(1, 4, 5, 20, 30, 6);

        // Step 2: Use Stream to filter numbers divisible by 5
        List<Integer> divisibleByFive = numbers.stream()
            .filter(n -> n % 5 == 0)
            .collect(Collectors.toList());

        // Step 3: Print the filtered result
        System.out.println("Numbers divisible by 5: " + divisibleByFive);
    }
}