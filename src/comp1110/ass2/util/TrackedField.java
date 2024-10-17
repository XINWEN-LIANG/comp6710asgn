package comp1110.ass2.util;

import java.util.Optional;

public class TrackedField<T> {
    private Optional<T> value;
    private boolean changed;

    public TrackedField(T initialValue) {
        this.value = Optional.ofNullable(initialValue);
        this.changed = false;
    }

    public Optional<T> getValue() {
        return value;
    }

    public void setValue(T newValue) {
        if ((!value.isPresent() && newValue != null) || (value.isPresent() && !value.get().equals(newValue))) {
            this.changed = true;
        }
        this.value = Optional.ofNullable(newValue);
    }

    public boolean isChanged() {
        return changed;
    }

    public void setChanged() {
        this.changed = true;
    }

    public void setUnchanged() {
        this.changed = false;
    }
}
