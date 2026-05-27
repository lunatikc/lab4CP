package lab4;
import java.util.List;


public final class WildcardDemo {
    private WildcardDemo() {
    }
    // 1) Unbounded wildcard: List<?> (тип невідомий)
    public static void printUnknownList(List<?> list) {
        System.out.println("Unbounded wildcard List<?>:");
        for (Object x : list) {
            System.out.println(" " + x);
        }
        // list.add(...) — заборонено (окрім null), бо тип невідомий
    }
    // 2) Upper-bounded wildcard: ? extends Number (зручно для читання)
    public static void printDoubles(List<? extends Double> list) {
        System.out.println("Upper-bounded wildcard List<? extends Double> (readonly style):");
        for (Double n : list) {
            System.out.println(" " + n + " (doubleValue=" + n.doubleValue() +
                    ")");
        }
        // list.add(1) — заборонено, бо реальний тип може бути List<Double>,List<Integer> тощо
    }
    // 3) Lower-bounded wildcard: ? super Integer (зручно для додавання Integer)
    public static void addSomeDoubles(List<? super Double> list) {
        System.out.println("Lower-bounded wildcard List<? super Integer> (writefriendly style):");
        list.add(1.1);
        list.add(2.2);
        list.add(3.3);
        // Читати можна лише як Object, бо точний тип невідомий
        for (Object x : list) {
            System.out.println(" " + x);
        }
    }
}
