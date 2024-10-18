package comp1110.ass2.util;

import java.util.function.BiFunction;
import java.util.function.Predicate;

public class Functions {
    public static final BiFunction<Integer, Integer, Integer> INT_ADD = new BiFunction<>() {
        public Integer apply(Integer u, Integer v) {
            return u + v;
        }
    };
    public static final BiFunction<Integer, Integer, Integer> INT_MINUS = new BiFunction<>() {
        public Integer apply(Integer u, Integer v) {
            return u - v;
        }
    };
    public static final Predicate<Integer> INT_GTEATER_THAN_0 = new Predicate<Integer>() {
        @Override
        public boolean test(Integer t) {
            return t > 0;
        }
    };

    @SuppressWarnings("unchecked")
    public static <T extends Cloneable> T objectClone(T obj) {
        try {
            return (T) obj.getClass().getMethod("clone").invoke(obj);
        } catch (Exception e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }
}
