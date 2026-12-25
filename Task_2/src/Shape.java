import java.awt.Color;


public abstract class Shape {

    protected final int cx;
    protected final int cy;
    protected final Color primaryColor;
    protected final Color secondaryColor;

    protected Shape(int cx, int cy, Color primaryColor, Color secondaryColor) {
        this.cx = cx;
        this.cy = cy;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
    }

    public abstract void render(PixelWriter canvas);

    public abstract String describe();

    protected static Color mix(Color from, Color to, double factor) {
        int r = channel(from.getRed(), to.getRed(), factor);
        int g = channel(from.getGreen(), to.getGreen(), factor);
        int b = channel(from.getBlue(), to.getBlue(), factor);
        return new Color(r, g, b);
    }

    private static int channel(int from, int to, double factor) {
        int v = (int) Math.round(from + factor * (to - from));
        return Math.max(0, Math.min(255, v));
    }
}