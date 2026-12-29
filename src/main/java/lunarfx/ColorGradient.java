package lunarfx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class ColorGradient {
    public record Stop(double position, int argb) {
        public Stop {
            if (!Double.isFinite(position) || position < 0 || position > 1)
                throw new IllegalArgumentException("position");
        }
    }

    private final List<Stop> stops;

    public ColorGradient(List<Stop> input) {
        var sorted = new ArrayList<>(input);
        sorted.sort(Comparator.comparingDouble(Stop::position));
        if (sorted.isEmpty()) throw new IllegalArgumentException("empty gradient");
        for (int i = 1; i < sorted.size(); i++) {
            if (sorted.get(i).position() == sorted.get(i - 1).position())
                throw new IllegalArgumentException("duplicate stop");
        }
        stops = List.copyOf(sorted);
    }

    public int sample(double position) {
        double t = Effects.clamp(position);
        if (t <= stops.getFirst().position()) return stops.getFirst().argb();
        for (int i = 1; i < stops.size(); i++) {
            Stop b = stops.get(i);
            if (t <= b.position()) {
                Stop a = stops.get(i - 1);
                return Effects.color(a.argb(), b.argb(),
                    (t - a.position()) / (b.position() - a.position()));
            }
        }
        return stops.getLast().argb();
    }

    public int[] texture(int size) {
        if (size < 2 || size > 65536) throw new IllegalArgumentException("size");
        int[] pixels = new int[size];
        for (int i = 0; i < size; i++) pixels[i] = sample(i / (double)(size - 1));
        return pixels;
    }
}
