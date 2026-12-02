package Iterator;

import java.util.Iterator;

public class FibonacciSequence implements Sequence {
    public static final int FIRST = 1;

    @Override
    public Iterator<Integer> iterator() {
        return new FibonacciIterator(this);
    }

    // Generates the next Fibonacci number from the two preceding ones.
    public int generateNext(int previous, int current) {
        return Math.addExact(previous, current);
    }

    // Whether the next number still fits in an int.
    public boolean canGenerateNext(int previous, int current) {
        return (long) previous + current <= Integer.MAX_VALUE;
    }
}
