package lab4;
import java.util.List;

public final class Utils {
    private Utils() {
    }
    // Generic method #1: print any array
    public static <T> void printArray(T[] array, String title) {
        System.out.println(title);
        for (T element : array) {
            System.out.println(" " + element);
        }
    }
    // Generic method #2: find max in List<T> using Comparable
    // (приклад generic-методу з обмеженням через Comparable)
    public static <T extends Comparable<? super T>> T max(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List is empty");
        }
        T best = list.get(0);
        for (T x : list) {
            if (x.compareTo(best) > 0) {
                best = x;
            }
        }
        return best;
    }

}
