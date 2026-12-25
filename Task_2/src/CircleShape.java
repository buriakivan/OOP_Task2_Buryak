import java.awt.Color;

public class CircleShape extends GradientFilledEllipse {

    public CircleShape(int cx, int cy, int radius,
                       Color centerColor, Color edgeColor) {
        super(cx, cy, radius, radius, centerColor, edgeColor);
    }

    @Override
    public String describe() {
        return "Окружность R=" + rx;
    }
}