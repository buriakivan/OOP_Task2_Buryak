import java.awt.Color;

public class GradientOutlineEllipse extends EllipseShape {

    public GradientOutlineEllipse(int cx, int cy, int rx, int ry,
                                  Color topLeftColor, Color bottomRightColor) {
        super(cx, cy, rx, ry, topLeftColor, bottomRightColor);
    }

    @Override
    protected boolean isFilled() {
        return false;
    }

    @Override
    protected Color pixelColor(int dx, int dy) {
        return mix(primaryColor, secondaryColor, distanceFactor(dx, dy));
    }

    @Override
    public String describe() {
        return "Контурный градиентный эллипс (" + rx + "x" + ry + ")";
    }
}