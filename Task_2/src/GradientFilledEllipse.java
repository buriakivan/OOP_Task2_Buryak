import java.awt.Color;

public class GradientFilledEllipse extends EllipseShape {

    public GradientFilledEllipse(int cx, int cy, int rx, int ry,
                                 Color centerColor, Color edgeColor) {
        super(cx, cy, rx, ry, centerColor, edgeColor);
    }

    @Override
    protected boolean isFilled() {
        return true;
    }

    @Override
    protected Color pixelColor(int dx, int dy) {
        return mix(primaryColor, secondaryColor, distanceFactor(dx, dy));
    }

    @Override
    public String describe() {
        return "Залитый градиентный эллипс (" + rx + "x" + ry + ")";
    }
}