package Iterator;

import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        Sequence fibonacci = new FibonacciSequence();

        // The sequence is unbounded, so the client sets the stop condition.
        System.out.println("First 10 Fibonacci numbers:");
        Iterator<Integer> iterator = fibonacci.iterator();
        for (int i = 0; i < 10 && iterator.hasNext(); i++) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        // Each iterator has its own state, so two can run independently.
        System.out.println("\nTwo independent iterators:");
        Iterator<Integer> a = fibonacci.iterator();
        Iterator<Integer> b = fibonacci.iterator();
        a.next();
        a.next();
        a.next();
        System.out.println("a after three steps -> " + a.next());
        System.out.println("b from the start    -> " + b.next());
    }
}
