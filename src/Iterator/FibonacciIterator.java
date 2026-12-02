package Iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class FibonacciIterator implements Iterator<Integer> {
    private final FibonacciSequence sequence;
    private int previous = 0;
    private int current = 0;
    private boolean started = false;

    public FibonacciIterator(FibonacciSequence sequence) {
        this.sequence = sequence;
    }

    @Override
    public boolean hasNext() {
        return !started || sequence.canGenerateNext(previous, current);
    }

    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException("The next Fibonacci number does not fit in an int");
        }
        if (!started) {
            started = true;
            current = FibonacciSequence.FIRST;
            return current;
        }
        int next = sequence.generateNext(previous, current);
        previous = current;
        current = next;
        return current;
    }
}
