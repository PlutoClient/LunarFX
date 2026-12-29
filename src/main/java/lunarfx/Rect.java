package lunarfx;

public record Rect(double x, double y, double width, double height) {
    public Rect {
        for (double n : new double[]{x,y,width,height})
            if (!Double.isFinite(n)) throw new IllegalArgumentException("nonfinite");
        if (width < 0 || height < 0) throw new IllegalArgumentException("size");
    }
    public boolean contains(double px, double py) {
        return px >= x && py >= y && px < x + width && py < y + height;
    }
    public Rect intersect(Rect other) {
        double left = Math.max(x, other.x);
        double top = Math.max(y, other.y);
        double right = Math.min(x + width, other.x + other.width);
        double bottom = Math.min(y + height, other.y + other.height);
        return new Rect(left, top, Math.max(0,right-left), Math.max(0,bottom-top));
    }
    public Rect inset(double padding) {
        if (!Double.isFinite(padding) || padding < 0) throw new IllegalArgumentException("padding");
        double dx = Math.min(padding, width / 2);
        double dy = Math.min(padding, height / 2);
        return new Rect(x+dx,y+dy,width-2*dx,height-2*dy);
    }
}
