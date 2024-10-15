package comp1110.ass2.util;

import java.util.function.BiFunction;

public class Functions {
    public static final BiFunction<Integer, Integer, Integer> INT_ADD = new BiFunction<>() {
        public Integer apply(Integer u, Integer v) {
            return u + v;
        }
    };
}
