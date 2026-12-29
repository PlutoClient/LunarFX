package lunarfx;

import java.util.ArrayList;
import java.util.List;

public final class HudLayout {
    private HudLayout() {}

    public static List<Rect> distribute(Rect area, int count, double gap, boolean vertical) {
        if (count < 1 || count > 10000 || !Double.isFinite(gap) || gap < 0)
            throw new IllegalArgumentException("layout");
        double length = vertical ? area.height() : area.width();
        double available = length - gap * (count - 1);
        if (available < 0) throw new IllegalArgumentException("insufficient space");
        double size = available / count;
        List<Rect> result = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            double offset = i * (size + gap);
            result.add(vertical
                ? new Rect(area.x(),area.y()+offset,area.width(),size)
                : new Rect(area.x()+offset,area.y(),size,area.height()));
        }
        return List.copyOf(result);
    }
}
