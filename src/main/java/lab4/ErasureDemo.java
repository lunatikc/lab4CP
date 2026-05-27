package lab4;
import java.util.ArrayList;
import java.util.List;

public final class ErasureDemo {
    private ErasureDemo() {
    }
    public static void run() {
        List<String> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        a.add("hello");
        b.add(123);
        // 1) У runtime generics "стираються": класи однакові
        System.out.println("Type erasure demo:");
        System.out.println(" a.getClass() = " + a.getClass().getName());
        System.out.println(" b.getClass() = " + b.getClass().getName());
        System.out.println(" a.getClass() == b.getClass() ? " + (a.getClass() == b.getClass()));
        // 2) Неможливо перевіряти instanceof з параметром типу (це compile-time заборона):
        // if (a instanceof List<String>) { } // НЕ КОМПІЛЮЄТЬСЯ
        // 3) Неможливо зробити new T() (приклад пояснюється в теорії)
    }
}
