package lab4;
import java.util.List;

public class NumericStats<T extends Number> {
    private final List<T> numbers;
    public NumericStats(List<T> numbers) {
        this.numbers = numbers;
    }
    // Використовуємо doubleValue(), бо T extends Number
    public double sum() {
        double s = 0.0;
        for (T x : numbers) {
            s += x.doubleValue();
        }
        return s;
    }
    public double average() {
        if (numbers.isEmpty()) {
            return 0.0;
        }
        return sum() / numbers.size();
    }
    public T first() {
        if (numbers.isEmpty()) {
            return null;
        }
        return numbers.get(0);
    }

}
