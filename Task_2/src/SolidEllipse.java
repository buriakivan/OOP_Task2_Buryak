import java.awt.Color;

public class SolidEllipse extends EllipseShape {

    public SolidEllipse(int cx, int cy, int rx, int ry, Color color) {
        super(cx, cy, rx, ry, color, color);
    }

    @Override
    protected boolean isFilled() {
        return true;
    }

    @Override
    protected Color pixelColor(int dx, int dy) {
        return primaryColor;
    }

    @Override
    public String describe() {
        return "Одноцветный эллипс (" + rx + "x" + ry + ")";
    }
}