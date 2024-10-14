package comp1110.ass2.util;

public class Tuple<A, B> {
    A itemA;
    B itemB;

    public Tuple(A a, B b) {
        this.itemA = a;
        this.itemB = b;
    }

    public static <A, B> Tuple<A, B> of(A a, B b) {
        return new Tuple<>(a, b);
    }

    public A getItemA() {
        return this.itemA;
    }

    public B getItemB() {
        return this.itemB;
    }
}
