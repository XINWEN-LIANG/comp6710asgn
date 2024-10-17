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

    public static <A, B> Tuple<A, B> of(Tuple<A, B> t) {
        return new Tuple<>(t.getItemA(), t.getItemB());
    }

    public A getItemA() {
        return this.itemA;
    }

    public B getItemB() {
        return this.itemB;
    }

    @Override
    public int hashCode() {
        int result = this.itemA.hashCode();
        result = 31 * result + this.itemB.hashCode();
        return result;
    }

    @Override
    public String toString() {
        StringBuffer builder = new StringBuffer("(");
        builder.append(this.itemA.toString()).append(",")
                .append(this.itemB.toString()).append(")");
        return builder.toString();
    }
}
