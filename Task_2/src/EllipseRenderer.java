import java.awt.Color;

public final class EllipseRenderer {

    private EllipseRenderer() {
    }

    public static void drawOutline(PixelWriter canvas, int cx, int cy, int rx, int ry, Color color) {
        fillGradient(canvas, cx, cy, rx, ry, color, color, false);
    }

    public static void drawOutline(
            PixelWriter canvas,
            int cx, int cy,
            int rx, int ry,
            Color topLeftColor,
            Color bottomRightColor
    ) {
        fillGradient(canvas, cx, cy, rx, ry, topLeftColor, bottomRightColor, false);
    }

    public static void fill(PixelWriter canvas, int cx, int cy, int rx, int ry, Color color) {
        fillGradient(canvas, cx, cy, rx, ry, color, color, true);
    }

    public static void fill(
            PixelWriter canvas,
            int cx, int cy,
            int rx, int ry,
            Color centerColor,
            Color edgeColor
    ) {
        fillGradient(canvas, cx, cy, rx, ry, centerColor, edgeColor, true);
    }

    private static void fillGradient(
            PixelWriter canvas,
            int cx, int cy,
            int rx, int ry,
            Color innerColor,
            Color outerColor,
            boolean filled
    ) {
        rx = Math.max(0, rx);
        ry = Math.max(0, ry);

        long rx2 = (long) rx * rx;
        long ry2 = (long) ry * ry;

        int px = 0;
        int py = ry;

        long horizontalStep = 2L * ry2 * (px + 1);
        long verticalStep = 2L * rx2 * (py - 1);
        long decision = ry2 - rx2 * ry + rx2 / 4;

        while (horizontalStep < verticalStep) {
            drawRow(canvas, cx, cy, px, py, rx, ry, innerColor, outerColor, filled);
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
            drawRow(canvas, cx, cy, px, py, rx, ry, innerColor, outerColor, filled);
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

    private static void drawRow(
            PixelWriter canvas,
            int cx, int cy,
            int offsetX, int offsetY,
            int rx, int ry,
            Color innerColor,
            Color outerColor,
            boolean filled
    ) {
        if (filled) {
            for (int dx = -offsetX; dx <= offsetX; dx++) {
                canvas.putPixel(cx + dx, cy + offsetY, rowColor(dx, offsetY, rx, ry, innerColor, outerColor));
            }
        } else {
            canvas.putPixel(cx + offsetX, cy + offsetY, edgeColor(offsetX, offsetY, rx, ry, innerColor, outerColor));
            canvas.putPixel(cx - offsetX, cy + offsetY, edgeColor(-offsetX, offsetY, rx, ry, innerColor, outerColor));
        }

        if (offsetY != 0) {
            if (filled) {
                for (int dx = -offsetX; dx <= offsetX; dx++) {
                    canvas.putPixel(cx + dx, cy - offsetY, rowColor(dx, -offsetY, rx, ry, innerColor, outerColor));
                }
            } else {
                canvas.putPixel(cx + offsetX, cy - offsetY, edgeColor(offsetX, -offsetY, rx, ry, innerColor, outerColor));
                canvas.putPixel(cx - offsetX, cy - offsetY, edgeColor(-offsetX, -offsetY, rx, ry, innerColor, outerColor));
            }
        }
    }

    private static Color edgeColor(int dx, int dy, int rx, int ry, Color from, Color to) {
        return mix(from, to, distanceFactor(dx, dy, rx, ry));
    }

    private static Color rowColor(int dx, int dy, int rx, int ry, Color from, Color to) {
        return mix(from, to, distanceFactor(dx, dy, rx, ry));
    }

    private static double distanceFactor(int dx, int dy, int rx, int ry) {
        if (rx == 0 && ry == 0) {
            return 0.0;
        }

        double distance = Math.hypot(dx, dy);
        double radius = Math.hypot(rx, ry);

        return Math.min(1.0, distance / radius);
    }

    private static Color mix(Color from, Color to, double factor) {
        int red = channel(from.getRed(), to.getRed(), factor);
        int green = channel(from.getGreen(), to.getGreen(), factor);
        int blue = channel(from.getBlue(), to.getBlue(), factor);

        return new Color(red, green, blue);
    }

    private static int channel(int from, int to, double factor) {
        int value = (int) Math.round(from + factor * (to - from));
        return Math.max(0, Math.min(255, value));
    }
}