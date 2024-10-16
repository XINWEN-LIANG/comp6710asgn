package comp1110.ass2.util;

public class TrackedField<T> {
    private T value;
    private boolean changed;

    public TrackedField(T initialValue) {
        this.value = initialValue;
        this.changed = false;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T newValue) {
        if ((value == null && newValue != null) || (value != null && !value.equals(newValue))) {
            this.changed = true;
        }
        this.value = newValue;
    }

    public boolean isChanged() {
        return changed;
    }

    public void setUnchanged() {
        this.changed = false;
    }
}
