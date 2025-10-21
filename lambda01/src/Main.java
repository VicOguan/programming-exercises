import java.util.*;
import java.util.function.*;

public class Main {

    public static void main(String[] args) {

        // 1️⃣ Runnable Example
        System.out.println("=== Runnable Example ===");

        // Old Way (Anonymous Class)
        Runnable oldRunnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Running using Anonymous Class");
            }
        };
        new Thread(oldRunnable).start();

        // Lambda Way
        Runnable lambdaRunnable = () -> System.out.println("Running using Lambda Expression");
        new Thread(lambdaRunnable).start();


        // 2️⃣ Comparator Example
        System.out.println("\n=== Comparator Example ===");
        List<String> names = Arrays.asList("Ludivico", "Hans", "Carl", "Vic", "Joemari");

        // Old Way
        Collections.sort(names, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return a.compareToIgnoreCase(b);
            }
        });
        System.out.println("Sorted (Old Way): " + names);

        // Lambda Way
        names.sort((a, b) -> a.compareToIgnoreCase(b));
        System.out.println("Sorted (Lambda Way): " + names);


        // 3️⃣ Consumer Example (forEach)
        System.out.println("\n=== Consumer Example (forEach) ===");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // Old Way
        System.out.println("Old Way:");
        numbers.forEach(new Consumer<Integer>() {
            @Override
            public void accept(Integer n) {
                System.out.println("Number: " + n);
            }
        });

        // Lambda Way
        System.out.println("Lambda Way:");
        numbers.forEach(n -> System.out.println("Number: " + n));


        // 4️⃣ Predicate Example (filtering)
        System.out.println("\n=== Predicate Example (filter) ===");

        // Old Way
        Predicate<Integer> oldPredicate = new Predicate<Integer>() {
            @Override
            public boolean test(Integer n) {
                return n % 2 == 0;
            }
        };
        System.out.print("Even Numbers (Old Way): ");
        numbers.stream().filter(oldPredicate).forEach(n -> System.out.print(n + " "));

        // Lambda Way
        System.out.print("\nEven Numbers (Lambda Way): ");
        numbers.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.print(n + " "));


        // 5️⃣ Function Example (mapping)
        System.out.println("\n\n=== Function Example (map) ===");

        // Old Way
        Function<Integer, Integer> oldFunction = new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer n) {
                return n * n;
            }
        };
        List<Integer> squaresOld = numbers.stream().map(oldFunction).toList();
        System.out.println("Squares (Old Way): " + squaresOld);

        // Lambda Way
        List<Integer> squaresLambda = numbers.stream().map(n -> n * n).toList();
        System.out.println("Squares (Lambda Way): " + squaresLambda);
    }
}
