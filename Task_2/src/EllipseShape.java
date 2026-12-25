import java.awt.Color;

public abstract class EllipseShape extends Shape {

    protected final int rx;
    protected final int ry;

    protected EllipseShape(int cx, int cy, int rx, int ry,
                           Color primaryColor, Color secondaryColor) {
        super(cx, cy, primaryColor, secondaryColor);
        this.rx = Math.max(0, rx);
        this.ry = Math.max(0, ry);
    }

    @Override
    public final void render(PixelWriter canvas) {
        rasterize(canvas);
    }

    /** Режим отрисовки: true — заливка, false — только контур. */
    protected abstract boolean isFilled();

    /** Цвет пикселя внутри строки (для заливки) или на границе (для контура). */
    protected abstract Color pixelColor(int dx, int dy);

    private void rasterize(PixelWriter canvas) {
        long rx2 = (long) rx * rx;
        long ry2 = (long) ry * ry;

        int px = 0;
        int py = ry;

        long horizontalStep = 2L * ry2 * (px + 1);
        long verticalStep = 2L * rx2 * (py - 1);
        long decision = ry2 - rx2 * ry + rx2 / 4;

        while (horizontalStep < verticalStep) {
            drawRow(canvas, px, py);
            px++;
            if (decision < 0) {
                horizontalStep += 2L * ry2;
                decision += horizontalStep + ry2;
            } else {
                py--;
                verticalStep -= 2L * rx2;
                decision += horizontalStep - verticalStep + ry2;
                horizontalStep += 2L * ry2;
            }
        }

        while (py >= 0) {
            drawRow(canvas, px, py);
            py--;
            if (decision > 0) {
                verticalStep -= 2L * rx2;
                decision -= verticalStep + rx2;
            } else {
                px++;
                horizontalStep += 2L * ry2;
                decision += horizontalStep - verticalStep - rx2;
                verticalStep -= 2L * rx2;
            }
        }
    }

    private void drawRow(PixelWriter canvas, int offsetX, int offsetY) {
        if (isFilled()) {
            for (int dx = -offsetX; dx <= offsetX; dx++) {
                canvas.putPixel(cx + dx, cy + offsetY, pixelColor(dx, offsetY));
            }
            if (offsetY != 0) {
                for (int dx = -offsetX; dx <= offsetX; dx++) {
                    canvas.putPixel(cx + dx, cy - offsetY, pixelColor(dx, -offsetY));
                }
            }
        } else {
            canvas.putPixel(cx + offsetX, cy + offsetY, pixelColor(offsetX, offsetY));
            canvas.putPixel(cx - offsetX, cy + offsetY, pixelColor(-offsetX, offsetY));
            if (offsetY != 0) {
                canvas.putPixel(cx + offsetX, cy - offsetY, pixelColor(offsetX, -offsetY));
                canvas.putPixel(cx - offsetX, cy - offsetY, pixelColor(-offsetX, -offsetY));
            }
        }
    }

    protected double distanceFactor(int dx, int dy) {
        if (rx == 0 && ry == 0) return 0.0;
        double distance = Math.hypot(dx, dy);
        double radius = Math.hypot(rx, ry);
        return Math.min(1.0, distance / radius);
    }
}