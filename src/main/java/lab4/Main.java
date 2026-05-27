package lab4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final String BOX_VALUE = "Generics Variant 14";
    private static final int PAIR_KEY = 14;
    private static final String PAIR_VALUE = "CS-14";

    public static void main(String[] args) {
        System.out.println("===== LR4: Generics (Variant 14) =====\n");
        demoGenericClass_Box();
        demoGenericClass_Pair();
        demoGenericMethod_PrintArray();
        demoGenericMethod_Max();
        demoBoundedTypes();
        demoWildcards();
        demoCompileTimeSafety();
        demoTypeErasure();
        System.out.println("\n===== Program finished =====");
    }

    // 1) Generic class: Box<T>
    private static void demoGenericClass_Box() {
        System.out.println("1) Generic class: Box<T>");
        Box<Integer> box = new Box<>();
        box.set(14);
        System.out.println(" " + box);
        System.out.println(" box.get() = " + box.get());
        System.out.println();
    }

    // 2) Generic class with 2 type params: Pair<K,V>
    private static void demoGenericClass_Pair() {
        System.out.println("2) Generic class: Pair<K,V>");
        Pair<Long, String> pair = new Pair<>(10L, "Trololo");
        System.out.println(" " + pair);
        System.out.println(" pair.getKey() = " + pair.getKey());
        System.out.println(" pair.getValue() = " + pair.getValue());
        System.out.println();
    }

    // 3) Generic method: printArray(T[])
    private static void demoGenericMethod_PrintArray() {
        System.out.println("3) Generic method: printArray(T[])");
        Integer[] array = {1, 2, 3, 4};
        Utils.printArray(array, " Array contents:");
        System.out.println();
    }

    // 4) Generic method with bound: max(List<T extends Comparable>)
    private static void demoGenericMethod_Max() {
        System.out.println("4) Generic method with bound: max(List<T>)");
        List<String> words = Arrays.asList("beta", "alpha", "gamma");
        String maxWord = Utils.max(words);
        System.out.println(" List = " + words);
        System.out.println(" max = " + maxWord + " (lexicographic)");
        System.out.println();
    }

    // 5) Bounded types: NumericStats<T extends Number>
    private static void demoBoundedTypes() {
        System.out.println("5) Bounded types: NumericStats<T extends Number>");
        List<Double> nums = Arrays.asList(10.5, 2.0, 3.5, 4.0);
        NumericStats<Double> stats = new NumericStats<>(nums);
        System.out.println(" numbers = " + nums);
        System.out.println(" sum = " + stats.sum());
        System.out.println(" average = " + stats.average());
        System.out.println();
    }

    // 6) Wildcards: ?, ? extends, ? super
    private static void demoWildcards() {
        System.out.println("6) Wildcards: ?, ? extends, ? super");
        List<Object> any = Arrays.asList("Ivan", 12, 3.14);
        WildcardDemo.printUnknownList(any);
        System.out.println();
        List<Double> Doubles = Arrays.asList(1.6, 2.2, 3.1);
        WildcardDemo.printDoubles(Doubles);
        System.out.println();
        List<Number> numList = new ArrayList<>();
        WildcardDemo.addSomeDoubles(numList);
        System.out.println();
    }

    // 7) Compile-time safety demonstration
    private static void demoCompileTimeSafety() {
        System.out.println("7) Compile-time safety (examples)");
        Box<String> box = new Box<>();
        box.set("OK");
        System.out.println(" Box<String> accepts only String.");
        // Нижче приклади, які НЕ КОМПІЛЮЮТЬСЯ (залишаються як демонстрація):
        // box.set(123); // compile-time error: incompatible types
        Pair<Integer, String> pair = new Pair<>(1, "one");
        System.out.println(" Pair<Integer,String> created: " + pair);
        // Pair<Integer, String> p2 = new Pair<>("wrong", 10); // compiletime error
        List<String> list = new ArrayList<>();
        list.add("A");
        // list.add(10); // compile-time error
        System.out.println(" List<String> cannot store Integer (compile-time protection).");
        System.out.println();
    }

    // 8) Type erasure
    private static void demoTypeErasure() {
        System.out.println("8) Type erasure");
        ErasureDemo.run();
    }
}

