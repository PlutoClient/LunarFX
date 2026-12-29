package lunarfx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/** Bounded, stable ordering of host-defined rendering commands. */
public final class RenderQueue<T> {
    public record Entry<T>(int layer, double depth, T command) {
        public Entry {
            if (!Double.isFinite(depth)) throw new IllegalArgumentException("depth");
            Objects.requireNonNull(command);
        }
    }

    private final int capacity;
    private final List<Entry<T>> entries = new ArrayList<>();

    public RenderQueue(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity");
        this.capacity = capacity;
    }

    public boolean submit(int layer, double depth, T command) {
        Entry<T> entry = new Entry<>(layer, depth, command);
        if (entries.size() >= capacity) return false;
        return entries.add(entry);
    }

    public List<Entry<T>> drain() {
        entries.sort(Comparator.<Entry<T>>comparingInt(Entry::layer)
            .thenComparing(Comparator.comparingDouble((Entry<T> e) -> e.depth()).reversed()));
        List<Entry<T>> result = List.copyOf(entries);
        entries.clear();
        return result;
    }

    public int size() { return entries.size(); }
    public void clear() { entries.clear(); }
}
